package defpackage;

import android.text.TextUtils;
public final class fh4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof fh4) {
            fh4 fh4Var = (fh4) obj;
            if (this.a == fh4Var.a && this.b == fh4Var.b && this.d == fh4Var.d && TextUtils.equals(this.c, fh4Var.c)) {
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
