package defpackage;

import java.util.Arrays;
public final class lve implements wp {
    public final byte a;

    public lve(o20 o20Var) {
        this.a = o20Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof lve) && a3h.a(Integer.valueOf(this.a), Integer.valueOf(((lve) obj).a)) && a3h.a(1, 1) && a3h.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (a3h.a(bool, bool)) {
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
