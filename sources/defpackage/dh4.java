package defpackage;

import android.text.TextUtils;
public final class dh4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof dh4) {
            dh4 dh4Var = (dh4) obj;
            if (this.a == dh4Var.a && this.b == dh4Var.b && this.d == dh4Var.d && TextUtils.equals(this.c, dh4Var.c)) {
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
