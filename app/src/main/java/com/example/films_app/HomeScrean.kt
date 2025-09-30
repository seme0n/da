package com.example.films_app

import android.app.Application
import android.provider.CalendarContract
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.films_app.ui.theme.mainFont

@Composable
fun HomeScrean(){
    var query by remember { mutableStateOf(value = "") }
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Colors.mainBackground)
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Moviesearch",
            fontFamily = mainFont,
            fontWeight = FontWeight.Medium,
            fontSize = 36.sp,
            color = Color.White,
            modifier = Modifier
                .padding(
                    top = 34.dp,
                    start = 46.dp,
                    end = 46.dp,
                    bottom = 24.dp
                )
        )
        TextField(
            value = query,
            onValueChange = { value ->
                query = value
            },
            tabel ={
                Text(

                )
            }

        )
        val selectedTabIndex by remember { mutableIntStateOf() }
        ScrollableTabRow(
            modifier = Modifier.fillMaxWidth().padding(
                top = 23.dp
            ),
            edgePadding = 24.dp,
            selectedTabIndex = selectedTabIndex,
            contentColor = Color.Transparent,
            indicator = {tabPosition ->
                val currentTabPosition =tabPosition[selectedTabIndex]
                Box(
                    modifier = Modifier
                        .tabIndicatorOffset(currentTabPosition)
                        .fillMaxWidth()
                        .height( 2.dp)
                        .clip(RectangleShape)
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(ApplicationColors.Red, ApplicationColors.Orange),
                                start = Offset(0F,40F),
                                end = Offset(100F,0F)
                            )
                        )
                )
            },
            divider = {}
        ) {
            categories.farFIndexed{index,title ->
                Tab(
                    onClick = {
                        selectedTabIndex = index
                    },
                    selected = selectedTabIndex == index,
                    text = {
                        Text(
                            text = title,
                            style = if (selectedTabIndex == index) {
                                ApplicationTypography.lato
                            }else{
                                typography.bodySmall
                            }
                        )
                    }
                )
            }
        }
        var selectedTabIndex by remember { mutableIntStateOf(0) }
        val category =remember { listOf("Фильмы", "Сериалы", "Документальные", "Спорт") }
        ScrollableTabRow(
            modifier = Modifier.fillMaxWidth()
                .padding(top = 23.dp),
            edgePadding = 24.dp,
            selectedTabIndex = selectedTabIndex,
            contentColor = Color.Transparent,
            indicator = {tabPosition ->
                val currentTabPosition =tabPosition[selectedTabIndex]
                Box(
                    modifier = Modifier
                        .tabIndicatorOffset(currentTabPosition)
                        .fillMaxWidth()
                        .height( 2.dp)
                        .clip(RectangleShape)
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(ApplicationColors.Red, ApplicationColors.Orange),
                                start = Offset(0F,100F),
                                end = Offset(40F,0F)
                            )
                        )
                )
            }
        ) { }
            }

        )


    }


}
@Preview
@Composable
Private fun HomeScreenPreview(){
    FilmPlayer@Theme{
        HomeScreen()
    }
}
