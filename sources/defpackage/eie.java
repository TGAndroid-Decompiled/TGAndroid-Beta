package defpackage;

import java.util.Arrays;
public final class eie implements jp {
    public static final eie b = new eie(null);
    public final String a;

    public eie(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eie)) {
            return false;
        }
        return kxh.a(this.a, ((eie) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
