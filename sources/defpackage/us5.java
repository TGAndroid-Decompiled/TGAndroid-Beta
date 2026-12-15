package defpackage;

import java.util.Arrays;
public final class us5 {
    public static final us5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new us5(obj);
    }

    public us5(uo4 uo4Var) {
        this.a = uo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof us5)) {
            return false;
        }
        us5 us5Var = (us5) obj;
        if (us5.class.equals(us5.class) && Float.compare(this.a, us5Var.a) == 0 && h6f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{us5.class, Float.valueOf(this.a), null});
    }
}
