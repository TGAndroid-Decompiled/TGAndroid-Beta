package defpackage;

import java.util.Arrays;
public final class izc implements xo {
    public final byte a;

    public izc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof izc) && l6f.a(Integer.valueOf(this.a), Integer.valueOf(((izc) obj).a)) && l6f.a(1, 1) && l6f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (l6f.a(bool, bool)) {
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
