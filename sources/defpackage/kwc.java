package defpackage;

import java.util.Arrays;
public final class kwc implements ko {
    public final byte a;

    public kwc(c10 c10Var) {
        this.a = c10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof kwc) && k3f.a(Integer.valueOf(this.a), Integer.valueOf(((kwc) obj).a)) && k3f.a(1, 1) && k3f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (k3f.a(bool, bool)) {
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
