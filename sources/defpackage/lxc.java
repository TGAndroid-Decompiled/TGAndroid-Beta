package defpackage;

import java.util.Arrays;
public final class lxc implements wo {
    public final byte a;

    public lxc(m10 m10Var) {
        this.a = m10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof lxc) && m4f.a(Integer.valueOf(this.a), Integer.valueOf(((lxc) obj).a)) && m4f.a(1, 1) && m4f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (m4f.a(bool, bool)) {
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
