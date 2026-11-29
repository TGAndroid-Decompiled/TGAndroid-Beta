package defpackage;

import java.util.Arrays;
public final class vrc implements xo {
    public final byte a;

    public vrc(d10 d10Var) {
        this.a = d10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof vrc) && fye.a(Integer.valueOf(this.a), Integer.valueOf(((vrc) obj).a)) && fye.a(1, 1) && fye.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (fye.a(bool, bool)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
