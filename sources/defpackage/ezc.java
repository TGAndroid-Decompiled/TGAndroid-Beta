package defpackage;

import java.util.Arrays;
public final class ezc implements xo {
    public final byte a;

    public ezc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ezc) && h6f.a(Integer.valueOf(this.a), Integer.valueOf(((ezc) obj).a)) && h6f.a(1, 1) && h6f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (h6f.a(bool, bool)) {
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
