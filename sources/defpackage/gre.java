package defpackage;

import java.util.Arrays;
public final class gre implements lp {
    public static final gre b = new gre(null);
    public final String a;

    public gre(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gre)) {
            return false;
        }
        return t5i.a(this.a, ((gre) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
