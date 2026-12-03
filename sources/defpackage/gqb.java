package defpackage;

import java.util.Arrays;
public final class gqb implements jo {
    public static final gqb b = new gqb(null);
    public final String a;

    public gqb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gqb)) {
            return false;
        }
        return p1f.a(this.a, ((gqb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
