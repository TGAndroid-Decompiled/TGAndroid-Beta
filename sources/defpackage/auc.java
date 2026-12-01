package defpackage;

import java.util.Arrays;
public final class auc implements vn {
    public final byte a;

    public auc(o00 o00Var) {
        this.a = o00Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof auc) && s0f.a(Integer.valueOf(this.a), Integer.valueOf(((auc) obj).a)) && s0f.a(1, 1) && s0f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (s0f.a(bool, bool)) {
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
