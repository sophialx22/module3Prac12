package com.example.mod3pr12.ui.theme
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.mod3pr12.R

val Montserrat = FontFamily(
    Font(R.font.montserratregular, FontWeight.Normal),
    Font(R.font.montserratbold, FontWeight.Bold),
    Font(R.font.montserratthin, FontWeight.Thin)
)

val AppTypography = Typography(
    titleMedium = TextStyle(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = Montserrat,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    )
)
