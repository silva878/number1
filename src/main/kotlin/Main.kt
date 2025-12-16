fun main() {
    print("Выберите номер задания для открытия (1/2)")
    val number = readln()
    when (number) {
        "1" -> number1()
        "2" -> number2()
        else -> println("Некорректный ввод. Повторите попытку")
    }
}
fun number1(){
    agoToText(75600)
}
fun agoToText(Seconds: Int) {
    val isHourRange = Seconds >= 60 * 60 // Признак нахождения в диапазоне часов
    when (Seconds) {
        in 0..59 -> println("Был(а) только что")
        in 60..60 * 60 - 1 -> displayTimeUnit(Seconds / 60, "минут")
        in 60 * 60..24 * 60 * 60 - 1 -> displayTimeUnit(Seconds / 3600, "часов")
        in 24 * 60 * 60..24 * 60 * 60 * 2 - 1 -> println("Был(а) вчера")
        in 24 * 60 * 60 * 2..24 * 60 * 60 * 3 - 1 -> println("Был(а) позавчера")
        else -> println("Был(а) давно")
    }
}


fun displayTimeUnit(timeUnits: Int, unitName: String) {
    val messageResult = when {
        timeUnits % 10 == 1 && timeUnits % 100 != 11 -> "${unitName.dropLast(1)}"
        timeUnits % 10 in 2..4 && !(timeUnits % 100 in 12..14) -> "${unitName.take(unitName.length - 1)}ы"
        else -> unitName
    }
    println("Был(а) $timeUnits $messageResult назад")
}


fun second() {
    agoToText(75600) // Примерно 21 час
    agoToText(120)   // Две минуты
    agoToText(1)     // Одна секунда
    agoToText(86400) // Ровно одни сутки
}
fun number2() {
    val comission:Int
    val comissionRate:Double
    var monthMax = 600000
    var sumMax = 150000
    val previousSum:Int

    print("Введите тип карты/счёта (по умолчанию VKPay) (VKPay/Mastercard/Maestro/Visa/Мир): ")
    var cardType = readln()
    if (cardType == "") cardType = "VKPay"
    print("Введите сумму предыдущих переводов за этот месяц: ")

    previousSum = readln().toInt()
    print("Введите сумму перевода: ")
    val sum = readln().toInt()

    when(cardType.lowercase()){
        "vkpay" -> {
            comission = 0
            comissionRate = 0.0
            monthMax = 40000
            sumMax = 15000
            maxCheck(sum, previousSum, sumMax, monthMax, comission, comissionRate, cardType)
        }
        "mastercard", "maestro" -> if (sum >= 75000) {
            comission = 20
            comissionRate = 0.006
            maxCheck(sum, previousSum, sumMax, monthMax, comission, comissionRate, cardType)
        }
        "visa", "мир" -> {
            comission = 35
            comissionRate = 0.0075
            maxCheck(sum, previousSum, sumMax, monthMax, comission, comissionRate, cardType)
        }
        else -> println("Ошибка! Неизвестный счёт!")
    }
}

fun maxCheck(sum:Int, previousSum:Int, sumMax:Int, monthMax:Int, comission:Int, comissionRate:Double, cardType:String){
    if (previousSum + sum < monthMax){
        if(sum < sumMax){
            println("Перевод по счёту $cardType на сумму $sum. Комиссия2" +
                    ": ${calculations(comission, comissionRate, sum)}")
        }
        else println("Невозможно выполнить перевод денежных средств: Сумма перевода превышает максимальную сумму перевода за раз!")
    }
    else println("Невозможно выполнить перевод денежных средств: Сумма переводов за месяц превысила максимальную сумму перевода!")
}

fun calculations(comission:Int, comissionRate:Double, sum:Int): Double{
    val resultSum = sum + comission + sum * comissionRate
    return resultSum
}