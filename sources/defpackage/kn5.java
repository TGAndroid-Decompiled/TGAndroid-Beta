package defpackage;

import java.util.Arrays;
public final class kn5 {
    public static final kn5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new kn5(obj);
    }

    public kn5(tl4 tl4Var) {
        this.a = tl4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kn5)) {
            return false;
        }
        kn5 kn5Var = (kn5) obj;
        if (kn5.class.equals(kn5.class) && Float.compare(this.a, kn5Var.a) == 0 && txe.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{kn5.class, Float.valueOf(this.a), null});
    }
}
