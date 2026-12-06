package defpackage;

import java.util.Arrays;
public final class bsb implements po {
    public static final bsb b = new bsb(null);
    public final String a;

    public bsb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bsb)) {
            return false;
        }
        return o3f.a(this.a, ((bsb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
