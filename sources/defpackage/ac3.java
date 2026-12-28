package defpackage;

import android.text.TextUtils;
public final class ac3 {
    public final String a;
    public final dt4 b;
    public final dt4 c;
    public final byte d;
    public final int e;

    public ac3(String str, dt4 dt4Var, dt4 dt4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        evh.f(z);
        evh.f(!TextUtils.isEmpty(str));
        this.a = str;
        dt4Var.getClass();
        this.b = dt4Var;
        dt4Var2.getClass();
        this.c = dt4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ac3.class == obj.getClass()) {
                ac3 ac3Var = (ac3) obj;
                if (this.d == ac3Var.d && this.e == ac3Var.e && this.a.equals(ac3Var.a) && this.b.equals(ac3Var.b) && this.c.equals(ac3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int k = du2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + k) * 31);
    }
}
