package day01

fun readInput(): List<String> =
    String.javaClass.getResource("/day01.txt")
        .readText()
        .lines()
        .filter { it.isNotBlank() }

fun parts(input: List<String>): Pair<Int, Int> {
    var zeroCounter1 = 0
    var zeroCounter2 = 0

    input.mapNotNull {
        Regex("([LR])([0-9]+)")
            .find(it)
    }.map { it.destructured }
        .map { (dir, num) ->
            dir to num.toInt()
        }.fold(50) { acc, (dir, num) ->
            var newAcc = when (dir) {
                "L" -> acc - num
                "R" -> acc + num
                else -> throw IllegalArgumentException("Invalid direction: $dir")
            }
            var flippedDown = false

            while (newAcc < 0) {
                newAcc += 100
                if(acc != 0 || flippedDown)
                    zeroCounter2++
                flippedDown = true
            }

            while (newAcc > 99) {
                newAcc -= 100
                if(newAcc != 0)
                    zeroCounter2++
            }

            if (newAcc == 0) {
                zeroCounter1++
                zeroCounter2++
            }

            newAcc
        }

    return zeroCounter1 to zeroCounter2
}

fun main() {
    val input = readInput()
    println(parts(input))
}