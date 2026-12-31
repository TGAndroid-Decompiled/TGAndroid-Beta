package defpackage;

import java.util.Arrays;
public final class fig implements lp {
    public final boolean equals(Object obj) {
        return obj instanceof fig;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{fig.class});
    }
}
