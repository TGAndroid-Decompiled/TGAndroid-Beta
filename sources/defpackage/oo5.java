package defpackage;

import java.util.Arrays;
public final class oo5 {
    public static final oo5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new oo5(obj);
    }

    public oo5(yl4 yl4Var) {
        this.a = yl4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oo5)) {
            return false;
        }
        oo5 oo5Var = (oo5) obj;
        if (oo5.class.equals(oo5.class) && Float.compare(this.a, oo5Var.a) == 0 && nze.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{oo5.class, Float.valueOf(this.a), null});
    }
}
