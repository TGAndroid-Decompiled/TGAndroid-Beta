package defpackage;

import java.util.Arrays;
public final class kp5 {
    public static final kp5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new kp5(obj);
    }

    public kp5(vm4 vm4Var) {
        this.a = vm4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kp5)) {
            return false;
        }
        kp5 kp5Var = (kp5) obj;
        if (kp5.class.equals(kp5.class) && Float.compare(this.a, kp5Var.a) == 0 && o0f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{kp5.class, Float.valueOf(this.a), null});
    }
}
