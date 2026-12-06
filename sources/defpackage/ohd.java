package defpackage;

import java.util.Arrays;
public final class ohd implements po {
    public final boolean equals(Object obj) {
        return obj instanceof ohd;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{ohd.class});
    }
}
