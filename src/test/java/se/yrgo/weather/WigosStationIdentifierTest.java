package se.yrgo.weather;

import static org.assertj.core.api.Assertions.*;

import java.util.random.*;
import java.util.stream.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

class WigosStationIdentifierTest {

    // Just a silly little test to get things started
    @Test
    void testToString() {
        WigosStationIdentifier actual = new WigosStationIdentifier(0, 20000, 0, "02531");
        String expected = "0-20000-0-02531";

        assertThat(actual).hasToString(expected);
    }

    // Another silly test that uses a parameritized test with a method source
    @ParameterizedTest
    @ValueSource(strings = {"0-20000-0-02531", "0-1000-0-034531", "0-20000-0-abc"})
    void testCanParseToString(String idString) {
        WigosStationIdentifier identifier = WigosStationIdentifier.parse(idString);
        assertThat(identifier).hasToString(idString);
    }

}
