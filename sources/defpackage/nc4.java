package defpackage;

import android.text.TextUtils;
public final class nc4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof nc4) {
            nc4 nc4Var = (nc4) obj;
            if (this.a == nc4Var.a && this.b == nc4Var.b && this.d == nc4Var.d && TextUtils.equals(this.c, nc4Var.c)) {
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
