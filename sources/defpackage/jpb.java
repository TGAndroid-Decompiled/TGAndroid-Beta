package defpackage;

import java.util.Arrays;
public final class jpb implements vn {
    public static final jpb b = new jpb(null);
    public final String a;

    public jpb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jpb)) {
            return false;
        }
        return o0f.a(this.a, ((jpb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
