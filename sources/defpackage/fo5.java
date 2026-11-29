package defpackage;

import java.util.Arrays;
public final class fo5 {
    public static final fo5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new fo5(obj);
    }

    public fo5(bm4 bm4Var) {
        this.a = bm4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fo5)) {
            return false;
        }
        fo5 fo5Var = (fo5) obj;
        if (fo5.class.equals(fo5.class) && Float.compare(this.a, fo5Var.a) == 0 && fye.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{fo5.class, Float.valueOf(this.a), null});
    }
}
