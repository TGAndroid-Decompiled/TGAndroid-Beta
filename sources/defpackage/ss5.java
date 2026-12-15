package defpackage;

import java.util.Arrays;
public final class ss5 {
    public static final ss5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new ss5(obj);
    }

    public ss5(so4 so4Var) {
        this.a = so4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ss5)) {
            return false;
        }
        ss5 ss5Var = (ss5) obj;
        if (ss5.class.equals(ss5.class) && Float.compare(this.a, ss5Var.a) == 0 && x5f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{ss5.class, Float.valueOf(this.a), null});
    }
}
