package org.example.controller;

import org.example.model.Person;
import org.hamcrest.Matcher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.graalvm.collections.EconomicMap.emptyMap;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.CoreMatchers.anyOf;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.endsWith;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.everyItem;
import static org.hamcrest.CoreMatchers.hasItem;
import static org.hamcrest.CoreMatchers.hasItems;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.isA;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.CoreMatchers.sameInstance;
import static org.hamcrest.CoreMatchers.startsWith;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.blankString;
import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.emptyString;
import static org.hamcrest.Matchers.equalToIgnoringCase;
import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.samePropertyValuesAs;
import static org.hamcrest.collection.ArrayMatching.arrayContaining;
import static org.hamcrest.collection.IsArrayWithSize.arrayWithSize;
import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.hamcrest.collection.IsEmptyCollection.empty;
import static org.hamcrest.collection.IsIterableContainingInAnyOrder.containsInAnyOrder;
import static org.hamcrest.collection.IsIterableContainingInOrder.contains;
import static org.hamcrest.collection.IsMapContaining.hasEntry;
import static org.hamcrest.collection.IsMapContaining.hasKey;
import static org.hamcrest.collection.IsMapContaining.hasValue;
import static org.hamcrest.number.OrderingComparison.greaterThan;
import static org.hamcrest.number.OrderingComparison.greaterThanOrEqualTo;
import static org.hamcrest.number.OrderingComparison.lessThan;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HamcrestExampleTest {

    private List<String> stringList;
    private List<Integer> numberList;
    private Map<String, Integer> sampleMap;
    private Person testPerson;

    @BeforeEach
    void setUp() {
        stringList = Arrays.asList("apple", "banana", "cherry", "date");
        numberList = Arrays.asList(1, 2, 3, 4, 5);

        sampleMap = new HashMap<>();
        sampleMap.put("one", 1);
        sampleMap.put("two", 2);
        sampleMap.put("three", 3);

        testPerson = new Person("John", 30, "john@example.com");
    }

    // 1. STRING MATCHERS
    @Test
    void testStringMatchers() {
        String text = "Hello World";

        assertThat(text, containsString("World"));
        assertThat(text, startsWith("Hello"));
        assertThat(text, endsWith("World"));
        assertThat(text, equalToIgnoringCase("hello world"));
        assertThat("", emptyString());
        assertThat("   ", blankString());
    }

    // 2. COLLECTION MATCHERS
    @Test
    void testCollectionMatchers() {
        assertThat(stringList, hasSize(4));
        assertThat(stringList, not(empty()));
        assertThat(stringList, hasItem("banana"));
        assertThat(stringList, hasItems("apple", "cherry"));
        assertThat(stringList, contains("apple", "banana", "cherry", "date"));
        assertThat(stringList, containsInAnyOrder("date", "cherry", "banana", "apple"));
        assertThat(stringList, everyItem(notNullValue()));
    }

    // 3. NUMBER MATCHERS
    @Test
    void testNumberMatchers() {
        int number = 42;
        double pi = 3.14159;

        assertThat(number, greaterThan(40));
        assertThat(number, lessThan(50));
        assertThat(number, greaterThanOrEqualTo(42));
        assertThat(pi, closeTo(3.14, 0.01));
        assertThat(number, is(42));
    }

    // 4. OBJECT MATCHERS
    @Test
    void testObjectMatchers() {
        String nullString = null;
        String notNullString = "test";

        assertThat(nullString, nullValue());
        assertThat(notNullString, notNullValue());
        assertThat(notNullString, instanceOf(String.class));
        assertThat(notNullString, isA(String.class));
        assertThat(notNullString, sameInstance(notNullString));
    }

    // 5. LOGICAL MATCHERS
    @Test
    void testLogicalMatchers() {
        int value = 15;

        assertThat(value, allOf(
                greaterThan(10),
                lessThan(20),
                not(equalTo(13))
        ));

        assertThat(value, anyOf(
                equalTo(10),
                equalTo(15),
                equalTo(20)
        ));

        assertThat(value, not(equalTo(0)));
    }

    // 6. BEAN MATCHERS
    @Test
    void testBeanMatchers() {
        assertThat(testPerson, hasProperty("name"));
        assertThat(testPerson, hasProperty("name", equalTo("John")));
        assertThat(testPerson, hasProperty("age", greaterThan(18)));

        Person expectedPerson = new Person("John", 30, "john@example.com");
        assertThat(testPerson, samePropertyValuesAs(expectedPerson));
    }

    // 7. MAP MATCHERS
    @Test
    void testMapMatchers() {
        assertThat(sampleMap, hasKey("one"));
        assertThat(sampleMap, hasValue(2));
        assertThat(sampleMap, hasEntry("three", 3));
        assertThat(sampleMap, not(emptyMap()));
    }

    // 8. ARRAY MATCHERS
    @Test
    void testArrayMatchers() {
        String[] stringArray = {"a", "b", "c"};
        Integer[] intArray = {1, 2, 3};

        assertThat(stringArray, arrayWithSize(3));
        assertThat(stringArray, arrayContaining("a", "b", "c"));
        assertThat(intArray, arrayWithSize(3));
    }

    // 9. CUSTOM MATCHERS
    @Test
    void testCustomMatchers() {
        assertThat(4, isEven());
        assertThat("test@example.com", isValidEmail());
        assertThat(5, isPositive());
    }

    // 10. EXCEPTION TESTING
    @Test
    void testExceptionMatchers() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> {
                    throw new IllegalArgumentException("Invalid input");
                });

        assertThat(exception, instanceOf(IllegalArgumentException.class));
        assertThat(exception.getMessage(), containsString("Invalid"));
    }

    //     11. COMPLEX COMBINATIONS
    @Test
    void testComplexCombinations() {
        List<Person> people = Arrays.asList(
                new Person("Alice", 25, "alice@example.com"),
                new Person("Bob", 30, "bob@example.com"),
                new Person("Charlie", 35, "charlie@example.com")
        );

        assertThat(people,
                allOf(
                        (Matcher) hasSize(3),
                        (Matcher) everyItem(
                                allOf(
                                        hasProperty("age", greaterThan(18)),
                                        hasProperty("email", containsString("@"))
                                )
                        ),
                        hasItem(hasProperty("name", equalTo("Bob")))
                )
        );
    }

    // Custom Matcher implementations
    private static org.hamcrest.Matcher<Integer> isEven() {
        return new org.hamcrest.TypeSafeMatcher<Integer>() {
            @Override
            protected boolean matchesSafely(Integer number) {
                return number % 2 == 0;
            }

            @Override
            public void describeTo(org.hamcrest.Description description) {
                description.appendText("an even number");
            }
        };
    }

    private static org.hamcrest.Matcher<String> isValidEmail() {
        return new org.hamcrest.TypeSafeMatcher<String>() {
            @Override
            protected boolean matchesSafely(String email) {
                return email != null && email.contains("@") && email.contains(".");
            }

            @Override
            public void describeTo(org.hamcrest.Description description) {
                description.appendText("a valid email address");
            }
        };
    }

    private static org.hamcrest.Matcher<Integer> isPositive() {
        return new org.hamcrest.TypeSafeMatcher<Integer>() {
            @Override
            protected boolean matchesSafely(Integer number) {
                return number > 0;
            }

            @Override
            public void describeTo(org.hamcrest.Description description) {
                description.appendText("a positive number");
            }
        };
    }
}