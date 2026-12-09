package defpackage;

import android.text.TextUtils;
public final class fc3 {
    public final String a;
    public final ur4 b;
    public final ur4 c;
    public final byte d;
    public final int e;

    public fc3(String str, ur4 ur4Var, ur4 ur4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        p5f.f(z);
        p5f.f(!TextUtils.isEmpty(str));
        this.a = str;
        ur4Var.getClass();
        this.b = ur4Var;
        ur4Var2.getClass();
        this.c = ur4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && fc3.class == obj.getClass()) {
                fc3 fc3Var = (fc3) obj;
                if (this.d == fc3Var.d && this.e == fc3Var.e && this.a.equals(fc3Var.a) && this.b.equals(fc3Var.b) && this.c.equals(fc3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = lu2.i((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + i) * 31);
    }
}
