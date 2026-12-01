package defpackage;

import java.util.Arrays;
public final class vtc implements vn {
    public final byte a;

    public vtc(o00 o00Var) {
        this.a = o00Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof vtc) && o0f.a(Integer.valueOf(this.a), Integer.valueOf(((vtc) obj).a)) && o0f.a(1, 1) && o0f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (o0f.a(bool, bool)) {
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
