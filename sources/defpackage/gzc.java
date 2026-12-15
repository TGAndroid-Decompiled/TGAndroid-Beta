package defpackage;

import java.util.Arrays;
public final class gzc implements xo {
    public final byte a;

    public gzc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof gzc) && j6f.a(Integer.valueOf(this.a), Integer.valueOf(((gzc) obj).a)) && j6f.a(1, 1) && j6f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (j6f.a(bool, bool)) {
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
