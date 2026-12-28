package defpackage;

import java.util.Arrays;
public final class bt5 {
    public static final bt5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new bt5(obj);
    }

    public bt5(op4 op4Var) {
        this.a = op4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bt5)) {
            return false;
        }
        bt5 bt5Var = (bt5) obj;
        if (bt5.class.equals(bt5.class) && Float.compare(this.a, bt5Var.a) == 0 && tth.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{bt5.class, Float.valueOf(this.a), null});
    }
}
