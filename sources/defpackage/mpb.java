package defpackage;

import java.util.Arrays;
public final class mpb implements vn {
    public static final mpb b = new mpb(null);
    public final String a;

    public mpb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mpb)) {
            return false;
        }
        return r0f.a(this.a, ((mpb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
