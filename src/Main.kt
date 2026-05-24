import com.sun.source.util.Trees

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = "Kotlin"
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    println("Hello, " + name + "!")

    for (i in 1..5) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        println("i = $i")
    }
    val passenger: Int = 18;

    val document = if (passenger > 14)
        "Паспорт"
    else
        "свидетельство о рождении"

    println(document)
    println(passenger)

    when (passenger) {
        in 14..18 -> println("паспорт")
        in 0..13 -> println("свидетельство о рождении'")
    }

    when {
        passenger == 14 -> println("Паспорт")
        passenger < 13 -> println("Свидетельство о рождении")
        passenger == 18 -> println("Нужен паспорт")
    }

    val day = 2
    var dayOfweek = when (day) {
        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        4 -> "Thursday"
        else -> "Unknown"
    }

    println(dayOfweek)

    println(getNumberMax(3, 5))

    val user = User("valeron", 23)
    val user1 = User("olga", 25)
    println(user1.name)

//    коллекции

    val numbers = listOf(1, 2, 3, 5, 7)
    println(numbers)
    println(numbers[0])
    for (number in numbers) {
        println(number)
    }

    val weeksales = mutableListOf(1, 2, 3, 4, 6)
    weeksales.add(89)
//    weeksales.remove(1)
    weeksales.removeAt(2)
    println(weeksales)

    val lmb = { a: Int, b: Int ->
        val result = if (a < b)
            b
        else
            a

        result
    }

    val res = lmb(3, 4)
    println(res)

    val usr1 = User("valeron", 30)
    val usr2 = User("semen", 17)
    val usr3 = User("vasya", 26)
    val usr4 = User("andrey", 14)

    val users = listOf<User>(usr1, usr2, usr3, usr4)

    val filteredUsers = filterByCondition(users){it.name[0] == 'v' }


    println(filteredUsers)

}

data class User(var name: String, var age: Int)

fun conditionUser(user: User): Boolean {
    if (user.age > 18) {
        return true
    }

    return false
}

fun letterUser(user: User): Boolean {
    return user.name[0] == 'v'
}

fun filterByCondition(users: List<User>, condition: (User) -> Boolean): List<User> {
    val filteredUsers = mutableListOf<User>()
    for (user in users) {
        if (condition(user)) {
            filteredUsers.add(user)
        }
    }

    return filteredUsers
}

fun getNumberMax(firstNumber: Int, secondNumber: Int): Int {
    if (firstNumber < secondNumber) return secondNumber

    return firstNumber
}