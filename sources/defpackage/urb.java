package defpackage;

import java.util.Arrays;
public final class urb implements ko {
    public static final urb b = new urb(null);
    public final String a;

    public urb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof urb)) {
            return false;
        }
        return k3f.a(this.a, ((urb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
