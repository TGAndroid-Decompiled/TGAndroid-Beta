package defpackage;

import java.util.Arrays;
public final class ssb implements wo {
    public static final ssb b = new ssb(null);
    public final String a;

    public ssb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ssb)) {
            return false;
        }
        return d4f.a(this.a, ((ssb) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
