package defpackage;

import java.util.Arrays;
public final class gq5 {
    public static final gq5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new gq5(obj);
    }

    public gq5(qn4 qn4Var) {
        this.a = qn4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gq5)) {
            return false;
        }
        gq5 gq5Var = (gq5) obj;
        if (gq5.class.equals(gq5.class) && Float.compare(this.a, gq5Var.a) == 0 && p1f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{gq5.class, Float.valueOf(this.a), null});
    }
}
