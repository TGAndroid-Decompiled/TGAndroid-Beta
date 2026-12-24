package defpackage;

import java.util.Arrays;
public final class r4c implements yp {
    public static final r4c b = new r4c(null);
    public final String a;

    public r4c(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r4c)) {
            return false;
        }
        return tjf.a(this.a, ((r4c) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
