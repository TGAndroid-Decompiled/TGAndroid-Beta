package defpackage;

import java.util.Arrays;
public final class ife implements jp {
    public static final ife b = new ife(null);
    public final String a;

    public ife(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ife)) {
            return false;
        }
        return tth.a(this.a, ((ife) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
