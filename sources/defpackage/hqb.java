package defpackage;

import java.util.Arrays;
public final class hqb implements ko {
    public static final hqb b = new hqb(null);
    public final String a;

    public hqb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hqb)) {
            return false;
        }
        return p1f.a(this.a, ((hqb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
