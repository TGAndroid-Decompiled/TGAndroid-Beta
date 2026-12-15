package defpackage;

import android.text.TextUtils;
public final class lc4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof lc4) {
            lc4 lc4Var = (lc4) obj;
            if (this.a == lc4Var.a && this.b == lc4Var.b && this.d == lc4Var.d && TextUtils.equals(this.c, lc4Var.c)) {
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
