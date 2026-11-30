package defpackage;

import android.text.TextUtils;
public final class ia3 {
    public final String a;
    public final np4 b;
    public final np4 c;
    public final byte d;
    public final int e;

    public ia3(String str, np4 np4Var, np4 np4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        u0f.f(z);
        u0f.f(!TextUtils.isEmpty(str));
        this.a = str;
        np4Var.getClass();
        this.b = np4Var;
        np4Var2.getClass();
        this.c = np4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ia3.class == obj.getClass()) {
                ia3 ia3Var = (ia3) obj;
                if (this.d == ia3Var.d && this.e == ia3Var.e && this.a.equals(ia3Var.a) && this.b.equals(ia3Var.b) && this.c.equals(ia3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int j = ls2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + j) * 31);
    }
}
