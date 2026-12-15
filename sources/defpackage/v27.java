package defpackage;

import java.util.Arrays;
public final class v27 {
    public final long a;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof v27) && this.a == ((v27) obj).a && h6f.a(null, null)) {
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
