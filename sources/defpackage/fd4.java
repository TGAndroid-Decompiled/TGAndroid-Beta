package defpackage;

import android.text.TextUtils;
public final class fd4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof fd4) {
            fd4 fd4Var = (fd4) obj;
            if (this.a == fd4Var.a && this.b == fd4Var.b && this.d == fd4Var.d && TextUtils.equals(this.c, fd4Var.c)) {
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
