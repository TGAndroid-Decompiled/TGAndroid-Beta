package defpackage;

import android.text.TextUtils;
public final class ma3 {
    public final String a;
    public final qq4 b;
    public final qq4 c;
    public final byte d;
    public final int e;

    public ma3(String str, qq4 qq4Var, qq4 qq4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        a7i.f(z);
        a7i.f(!TextUtils.isEmpty(str));
        this.a = str;
        qq4Var.getClass();
        this.b = qq4Var;
        qq4Var2.getClass();
        this.c = qq4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ma3.class == obj.getClass()) {
                ma3 ma3Var = (ma3) obj;
                if (this.d == ma3Var.d && this.e == ma3Var.e && this.a.equals(ma3Var.a) && this.b.equals(ma3Var.b) && this.c.equals(ma3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int k = os2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + k) * 31);
    }
}
