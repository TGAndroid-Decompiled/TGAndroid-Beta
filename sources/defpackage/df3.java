package defpackage;

import android.text.TextUtils;
public final class df3 {
    public final String a;
    public final gx4 b;
    public final gx4 c;
    public final byte d;
    public final int e;

    public df3(String str, gx4 gx4Var, gx4 gx4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        tjf.f(z);
        tjf.f(!TextUtils.isEmpty(str));
        this.a = str;
        gx4Var.getClass();
        this.b = gx4Var;
        gx4Var2.getClass();
        this.c = gx4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && df3.class == obj.getClass()) {
                df3 df3Var = (df3) obj;
                if (this.d == df3Var.d && this.e == df3Var.e && this.a.equals(df3Var.a) && this.b.equals(df3Var.b) && this.c.equals(df3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int k = yw2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + k) * 31);
    }
}
