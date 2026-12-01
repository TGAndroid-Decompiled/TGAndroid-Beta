package defpackage;

import android.text.TextUtils;
public final class cb3 {
    public final String a;
    public final kq4 b;
    public final kq4 c;
    public final byte d;
    public final int e;

    public cb3(String str, kq4 kq4Var, kq4 kq4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        x1f.f(z);
        x1f.f(!TextUtils.isEmpty(str));
        this.a = str;
        kq4Var.getClass();
        this.b = kq4Var;
        kq4Var2.getClass();
        this.c = kq4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && cb3.class == obj.getClass()) {
                cb3 cb3Var = (cb3) obj;
                if (this.d == cb3Var.d && this.e == cb3Var.e && this.a.equals(cb3Var.a) && this.b.equals(cb3Var.b) && this.c.equals(cb3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int j = et2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + j) * 31);
    }
}
