package defpackage;

import android.text.TextUtils;
public final class be3 {
    public final String a;
    public final ew4 b;
    public final ew4 c;
    public final byte d;
    public final int e;

    public be3(String str, ew4 ew4Var, ew4 ew4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        nif.f(z);
        nif.f(!TextUtils.isEmpty(str));
        this.a = str;
        ew4Var.getClass();
        this.b = ew4Var;
        ew4Var2.getClass();
        this.c = ew4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && be3.class == obj.getClass()) {
                be3 be3Var = (be3) obj;
                if (this.d == be3Var.d && this.e == be3Var.e && this.a.equals(be3Var.a) && this.b.equals(be3Var.b) && this.c.equals(be3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int k = xv2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + k) * 31);
    }
}
