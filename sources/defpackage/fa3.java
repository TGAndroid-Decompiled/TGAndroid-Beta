package defpackage;

import android.text.TextUtils;
public final class fa3 {
    public final String a;
    public final ip4 b;
    public final ip4 c;
    public final byte d;
    public final int e;

    public fa3(String str, ip4 ip4Var, ip4 ip4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        yye.f(z);
        yye.f(!TextUtils.isEmpty(str));
        this.a = str;
        ip4Var.getClass();
        this.b = ip4Var;
        ip4Var2.getClass();
        this.c = ip4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fa3.class == obj.getClass()) {
                fa3 fa3Var = (fa3) obj;
                if (this.d == fa3Var.d && this.e == fa3Var.e && this.a.equals(fa3Var.a) && this.b.equals(fa3Var.b) && this.c.equals(fa3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int j = ks2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + j) * 31);
    }
}
