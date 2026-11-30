package defpackage;

import java.util.Arrays;
public final class gob implements wn {
    public static final gob b = new gob(null);
    public final String a;

    public gob(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gob)) {
            return false;
        }
        return nze.a(this.a, ((gob) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
