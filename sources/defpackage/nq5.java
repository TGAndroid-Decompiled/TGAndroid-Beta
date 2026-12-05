package defpackage;

import java.util.Arrays;
public final class nq5 {
    public static final nq5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new nq5(obj);
    }

    public nq5(zn4 zn4Var) {
        this.a = zn4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nq5)) {
            return false;
        }
        nq5 nq5Var = (nq5) obj;
        if (nq5.class.equals(nq5.class) && Float.compare(this.a, nq5Var.a) == 0 && k3f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{nq5.class, Float.valueOf(this.a), null});
    }
}
