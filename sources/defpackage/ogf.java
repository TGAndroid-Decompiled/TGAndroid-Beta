package defpackage;

import java.util.Arrays;
public final class ogf implements wp {
    public final boolean equals(Object obj) {
        return obj instanceof ogf;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{ogf.class});
    }
}
