package defpackage;

import java.util.Arrays;
public final class it5 {
    public static final it5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new it5(obj);
    }

    public it5(to4 to4Var) {
        this.a = to4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof it5)) {
            return false;
        }
        it5 it5Var = (it5) obj;
        if (it5.class.equals(it5.class) && Float.compare(this.a, it5Var.a) == 0 && o9f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{it5.class, Float.valueOf(this.a), null});
    }
}
