package defpackage;

import java.util.Arrays;
public final class rwc implements po {
    public final byte a;

    public rwc(h10 h10Var) {
        this.a = h10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof rwc) && o3f.a(Integer.valueOf(this.a), Integer.valueOf(((rwc) obj).a)) && o3f.a(1, 1) && o3f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (o3f.a(bool, bool)) {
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
