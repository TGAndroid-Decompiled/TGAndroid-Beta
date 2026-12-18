package defpackage;

import java.util.Arrays;
public final class sx5 {
    public static final sx5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new sx5(obj);
    }

    public sx5(ns4 ns4Var) {
        this.a = ns4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sx5)) {
            return false;
        }
        sx5 sx5Var = (sx5) obj;
        if (sx5.class.equals(sx5.class) && Float.compare(this.a, sx5Var.a) == 0 && ghf.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{sx5.class, Float.valueOf(this.a), null});
    }
}
