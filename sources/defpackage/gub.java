package defpackage;

import java.util.Arrays;
public final class gub implements xo {
    public static final gub b = new gub(null);
    public final String a;

    public gub(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gub)) {
            return false;
        }
        return x5f.a(this.a, ((gub) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
