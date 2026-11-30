package defpackage;

import java.util.Arrays;
public final class lrc implements vn {
    public final byte a;

    public lrc(d00 d00Var) {
        this.a = d00Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof lrc) && txe.a(Integer.valueOf(this.a), Integer.valueOf(((lrc) obj).a)) && txe.a(1, 1) && txe.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (txe.a(bool, bool)) {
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
