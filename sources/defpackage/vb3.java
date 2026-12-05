package defpackage;

import android.text.TextUtils;
public final class vb3 {
    public final String a;
    public final mr4 b;
    public final mr4 c;
    public final byte d;
    public final int e;

    public vb3(String str, mr4 mr4Var, mr4 mr4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        q4f.f(z);
        q4f.f(!TextUtils.isEmpty(str));
        this.a = str;
        mr4Var.getClass();
        this.b = mr4Var;
        mr4Var2.getClass();
        this.c = mr4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && vb3.class == obj.getClass()) {
                vb3 vb3Var = (vb3) obj;
                if (this.d == vb3Var.d && this.e == vb3Var.e && this.a.equals(vb3Var.a) && this.b.equals(vb3Var.b) && this.c.equals(vb3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int j = zt2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + j) * 31);
    }
}
