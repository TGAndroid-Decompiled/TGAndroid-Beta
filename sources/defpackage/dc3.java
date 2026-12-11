package defpackage;

import android.text.TextUtils;
public final class dc3 {
    public final String a;
    public final sr4 b;
    public final sr4 c;
    public final byte d;
    public final int e;

    public dc3(String str, sr4 sr4Var, sr4 sr4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        g5f.f(z);
        g5f.f(!TextUtils.isEmpty(str));
        this.a = str;
        sr4Var.getClass();
        this.b = sr4Var;
        sr4Var2.getClass();
        this.c = sr4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dc3.class == obj.getClass()) {
                dc3 dc3Var = (dc3) obj;
                if (this.d == dc3Var.d && this.e == dc3Var.e && this.a.equals(dc3Var.a) && this.b.equals(dc3Var.b) && this.c.equals(dc3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = ku2.i((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + i) * 31);
    }
}
