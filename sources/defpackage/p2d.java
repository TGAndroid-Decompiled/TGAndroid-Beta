package defpackage;

import java.util.Arrays;
public final class p2d implements xo {
    public final byte a;

    public p2d(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof p2d) && p9f.a(Integer.valueOf(this.a), Integer.valueOf(((p2d) obj).a)) && p9f.a(1, 1) && p9f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (p9f.a(bool, bool)) {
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
