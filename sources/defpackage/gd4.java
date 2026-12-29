package defpackage;

import android.text.TextUtils;
public final class gd4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof gd4) {
            gd4 gd4Var = (gd4) obj;
            if (this.a == gd4Var.a && this.b == gd4Var.b && this.d == gd4Var.d && TextUtils.equals(this.c, gd4Var.c)) {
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
