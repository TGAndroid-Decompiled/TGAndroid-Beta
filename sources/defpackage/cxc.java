package defpackage;

import java.util.Arrays;
public final class cxc implements wo {
    public final byte a;

    public cxc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof cxc) && d4f.a(Integer.valueOf(this.a), Integer.valueOf(((cxc) obj).a)) && d4f.a(1, 1) && d4f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (d4f.a(bool, bool)) {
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
