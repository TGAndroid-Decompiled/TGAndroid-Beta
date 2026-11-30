package defpackage;

import android.text.TextUtils;
public final class ba4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof ba4) {
            ba4 ba4Var = (ba4) obj;
            if (this.a == ba4Var.a && this.b == ba4Var.b && this.d == ba4Var.d && TextUtils.equals(this.c, ba4Var.c)) {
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
