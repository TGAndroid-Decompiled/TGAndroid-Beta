package defpackage;

import java.util.Arrays;
public final class opb implements vn {
    public static final opb b = new opb(null);
    public final String a;

    public opb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof opb)) {
            return false;
        }
        return s0f.a(this.a, ((opb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
