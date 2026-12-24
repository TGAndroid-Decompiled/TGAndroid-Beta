package defpackage;

import android.text.TextUtils;
public final class ff3 {
    public final String a;
    public final ix4 b;
    public final ix4 c;
    public final byte d;
    public final int e;

    public ff3(String str, ix4 ix4Var, ix4 ix4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        alf.f(z);
        alf.f(!TextUtils.isEmpty(str));
        this.a = str;
        ix4Var.getClass();
        this.b = ix4Var;
        ix4Var2.getClass();
        this.c = ix4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ff3.class == obj.getClass()) {
                ff3 ff3Var = (ff3) obj;
                if (this.d == ff3Var.d && this.e == ff3Var.e && this.a.equals(ff3Var.a) && this.b.equals(ff3Var.b) && this.c.equals(ff3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int k = ax2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + k) * 31);
    }
}
