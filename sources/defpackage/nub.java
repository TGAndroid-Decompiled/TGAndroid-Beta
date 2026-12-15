package defpackage;

import java.util.Arrays;
public final class nub implements xo {
    public static final nub b = new nub(null);
    public final String a;

    public nub(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nub)) {
            return false;
        }
        return h6f.a(this.a, ((nub) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
