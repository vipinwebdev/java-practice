import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        findFirstNonRepeatingCharacter("aabbccddmkkl");
//        duplicateCharactersFromString("Programming");
//        int[] arr = {4, 2, 10, 1, 3, 5, 1, 2, 9, 6};
//        sortArrayInAscendingOrder(arr);
//        calculateWordsFrequency("Hello world Java Developers Welcome to the world of Java");
//        countFrequencyOfEachDigit(297297434567L);
//        checkAnagrams("listen","silent");
//        checkAnagrams("hello", "world");
//        String[] inputArray = {"banana", "Apple", "cherry", "Mango", "apple", "blueberry"};
//        sortStringArrayAlphabetically(inputArray);
//        int[] numArr = {10, 20, 30, 40, 50, 50, 30};
//        secondHighestNumberFromArray(numArr);
//        charactersSortedByFrequency();
        reverseTheWords("Hello World Bye");
    }



    private static void findFirstNonRepeatingCharacter(String input) {
        Optional<Map.Entry<Character, Long>> first = input.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c,LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .findFirst();

        first.ifPresent(System.out::println);
    }

    private static void duplicateCharactersFromString(String input) {
        Set<Character> duplicates = input.toLowerCase().chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
        System.out.println(duplicates);
    }

    static void sortArrayInAscendingOrder(int [] array) {
        Arrays.stream(array).distinct().sorted().forEach(System.out::println);
    }

    static void calculateWordsFrequency(String input) {
        Arrays.stream(input.split(" "))
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .forEach((key, value) -> System.out.println(key + "=" + value));
    }

    static void countFrequencyOfEachDigit(Long input) {
        input.toString().chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .forEach((key, value) -> System.out.println(key + "=" + value));
    }

    static void checkAnagrams(String input1, String input2) {
        if (input1.length() != input2.length()) {
            System.out.println("Not Anagrams");
            return;
        }
        System.out.println(Arrays.equals(
                input1.chars().sorted().toArray(),
                input2.chars().sorted().toArray()
        ));
    }

    static void sortStringArrayAlphabetically(String[] input) {
        Arrays.stream(input).sorted().forEach(System.out::println);
    }

    static void secondHighestNumberFromArray(int[] input) {
        IntStream.of(input)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .mapToInt(Integer::intValue)
                .skip(1)
                .findFirst()
                .ifPresent(System.out::println);
    }

    static void charactersSortedByFrequency() {
        String input = "aabbbcttere";
        input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
//                .sorted(Map.Entry.comparingByValue())
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach(e -> System.out.println(e.getKey()+"="+e.getValue()));

    }

    static void reverseTheWords(String input) {

        String string = Arrays.stream(input.split(" "))
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(), list -> {
                            Collections.reverse(list);
                            return String.join(" ", list);
                        }
                ));
        System.out.println(string);
    }
}