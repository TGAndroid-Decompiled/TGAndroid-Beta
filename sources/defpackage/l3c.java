package defpackage;

import java.util.Arrays;
public final class l3c implements yp {
    public static final l3c b = new l3c(null);
    public final String a;

    public l3c(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l3c)) {
            return false;
        }
        return lif.a(this.a, ((l3c) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
