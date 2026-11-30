package defpackage;

import java.util.Arrays;
public final class vsc implements wn {
    public final byte a;

    public vsc(d00 d00Var) {
        this.a = d00Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof vsc) && nze.a(Integer.valueOf(this.a), Integer.valueOf(((vsc) obj).a)) && nze.a(1, 1) && nze.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (nze.a(bool, bool)) {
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
