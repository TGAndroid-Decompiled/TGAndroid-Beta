package defpackage;

import java.util.Arrays;
public final class qy5 {
    public static final qy5 b;
    public final float a;

    static {
        ?? obj = new Object();
        obj.a = 0.5f;
        b = new qy5(obj);
    }

    public qy5(mt4 mt4Var) {
        this.a = mt4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qy5)) {
            return false;
        }
        qy5 qy5Var = (qy5) obj;
        if (qy5.class.equals(qy5.class) && Float.compare(this.a, qy5Var.a) == 0 && a3h.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{qy5.class, Float.valueOf(this.a), null});
    }
}
