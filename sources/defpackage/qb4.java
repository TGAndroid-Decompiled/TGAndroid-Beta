package defpackage;

import android.text.TextUtils;
public final class qb4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (obj instanceof qb4) {
            qb4 qb4Var = (qb4) obj;
            if (this.a == qb4Var.a && this.b == qb4Var.b && this.d == qb4Var.d && TextUtils.equals(this.c, qb4Var.c)) {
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
