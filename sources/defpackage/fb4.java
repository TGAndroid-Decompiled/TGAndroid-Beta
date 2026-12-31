package defpackage;

import android.text.TextUtils;
public final class fb4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof fb4) {
            fb4 fb4Var = (fb4) obj;
            if (this.a == fb4Var.a && this.b == fb4Var.b && this.d == fb4Var.d && TextUtils.equals(this.c, fb4Var.c)) {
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
