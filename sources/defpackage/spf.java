package defpackage;

import java.util.Arrays;
public final class spf implements jp {
    public final byte a;

    public spf(z10 z10Var) {
        this.a = z10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof spf) && kxh.a(Integer.valueOf(this.a), Integer.valueOf(((spf) obj).a)) && kxh.a(1, 1) && kxh.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (kxh.a(bool, bool)) {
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
