package defpackage;

import java.util.Arrays;
public final class pub implements xo {
    public static final pub b = new pub(null);
    public final String a;

    public pub(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pub)) {
            return false;
        }
        return j6f.a(this.a, ((pub) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
