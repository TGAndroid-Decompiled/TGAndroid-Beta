package defpackage;

import java.util.Arrays;
public final class uq5 {
    public static final uq5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new uq5(obj);
    }

    public uq5(ao4 ao4Var) {
        this.a = ao4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uq5)) {
            return false;
        }
        uq5 uq5Var = (uq5) obj;
        if (uq5.class.equals(uq5.class) && Float.compare(this.a, uq5Var.a) == 0 && o3f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{uq5.class, Float.valueOf(this.a), null});
    }
}
