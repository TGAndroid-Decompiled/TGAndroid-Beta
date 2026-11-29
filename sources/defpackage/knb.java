package defpackage;

import java.util.Arrays;
public final class knb implements xo {
    public static final knb b = new knb(null);
    public final String a;

    public knb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof knb)) {
            return false;
        }
        return fye.a(this.a, ((knb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
