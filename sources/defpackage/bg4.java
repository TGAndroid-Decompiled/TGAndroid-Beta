package defpackage;

import android.text.TextUtils;
public final class bg4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof bg4) {
            bg4 bg4Var = (bg4) obj;
            if (this.a == bg4Var.a && this.b == bg4Var.b && this.d == bg4Var.d && TextUtils.equals(this.c, bg4Var.c)) {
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
