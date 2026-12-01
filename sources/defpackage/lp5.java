package defpackage;

import java.util.Arrays;
public final class lp5 {
    public static final lp5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new lp5(obj);
    }

    public lp5(wm4 wm4Var) {
        this.a = wm4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lp5)) {
            return false;
        }
        lp5 lp5Var = (lp5) obj;
        if (lp5.class.equals(lp5.class) && Float.compare(this.a, lp5Var.a) == 0 && r0f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{lp5.class, Float.valueOf(this.a), null});
    }
}
