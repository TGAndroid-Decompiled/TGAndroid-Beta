package defpackage;

import java.util.Arrays;
public final class g07 {
    public final long a;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof g07) && this.a == ((g07) obj).a && t5i.a(null, null)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), 0, Boolean.FALSE, null});
    }
}
