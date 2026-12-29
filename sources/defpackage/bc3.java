package defpackage;

import android.text.TextUtils;
public final class bc3 {
    public final String a;
    public final et4 b;
    public final et4 c;
    public final byte d;
    public final int e;

    public bc3(String str, et4 et4Var, et4 et4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        wyh.f(z);
        wyh.f(!TextUtils.isEmpty(str));
        this.a = str;
        et4Var.getClass();
        this.b = et4Var;
        et4Var2.getClass();
        this.c = et4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bc3.class == obj.getClass()) {
                bc3 bc3Var = (bc3) obj;
                if (this.d == bc3Var.d && this.e == bc3Var.e && this.a.equals(bc3Var.a) && this.b.equals(bc3Var.b) && this.c.equals(bc3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int k = eu2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + k) * 31);
    }
}
