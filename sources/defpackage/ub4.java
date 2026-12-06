package defpackage;

import android.text.TextUtils;
public final class ub4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof ub4) {
            ub4 ub4Var = (ub4) obj;
            if (this.a == ub4Var.a && this.b == ub4Var.b && this.d == ub4Var.d && TextUtils.equals(this.c, ub4Var.c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 7;
        return this.c.hashCode() + i + ((this.a ? 1 : 0) * 31) + (this.d ? 1 : 0) + 2;
    }
}
