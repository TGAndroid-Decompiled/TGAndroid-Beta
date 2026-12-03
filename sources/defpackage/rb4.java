package defpackage;

import android.text.TextUtils;
public final class rb4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof rb4) {
            rb4 rb4Var = (rb4) obj;
            if (this.a == rb4Var.a && this.b == rb4Var.b && this.d == rb4Var.d && TextUtils.equals(this.c, rb4Var.c)) {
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
