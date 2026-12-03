package defpackage;

import java.util.Arrays;
public final class eq5 {
    public static final eq5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new eq5(obj);
    }

    public eq5(on4 on4Var) {
        this.a = on4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eq5)) {
            return false;
        }
        eq5 eq5Var = (eq5) obj;
        if (eq5.class.equals(eq5.class) && Float.compare(this.a, eq5Var.a) == 0 && p1f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{eq5.class, Float.valueOf(this.a), null});
    }
}
