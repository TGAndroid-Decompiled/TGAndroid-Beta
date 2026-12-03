package defpackage;

import java.util.Arrays;
public final class uuc implements jo {
    public final byte a;

    public uuc(b10 b10Var) {
        this.a = b10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof uuc) && p1f.a(Integer.valueOf(this.a), Integer.valueOf(((uuc) obj).a)) && p1f.a(1, 1) && p1f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (p1f.a(bool, bool)) {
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
