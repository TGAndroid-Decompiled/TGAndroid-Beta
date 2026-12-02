package defpackage;

import java.util.Arrays;
public final class fq5 {
    public static final fq5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new fq5(obj);
    }

    public fq5(pn4 pn4Var) {
        this.a = pn4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fq5)) {
            return false;
        }
        fq5 fq5Var = (fq5) obj;
        if (fq5.class.equals(fq5.class) && Float.compare(this.a, fq5Var.a) == 0 && q1f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{fq5.class, Float.valueOf(this.a), null});
    }
}
