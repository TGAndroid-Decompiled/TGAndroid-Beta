package defpackage;

import java.util.Arrays;
public final class vs5 {
    public static final vs5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new vs5(obj);
    }

    public vs5(vo4 vo4Var) {
        this.a = vo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vs5)) {
            return false;
        }
        vs5 vs5Var = (vs5) obj;
        if (vs5.class.equals(vs5.class) && Float.compare(this.a, vs5Var.a) == 0 && j6f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{vs5.class, Float.valueOf(this.a), null});
    }
}
