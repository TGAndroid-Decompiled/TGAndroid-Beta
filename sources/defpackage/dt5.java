package defpackage;

import java.util.Arrays;
public final class dt5 {
    public static final dt5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new dt5(obj);
    }

    public dt5(pp4 pp4Var) {
        this.a = pp4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dt5)) {
            return false;
        }
        dt5 dt5Var = (dt5) obj;
        if (dt5.class.equals(dt5.class) && Float.compare(this.a, dt5Var.a) == 0 && kxh.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{dt5.class, Float.valueOf(this.a), null});
    }
}
