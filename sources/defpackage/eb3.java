package defpackage;

import android.text.TextUtils;
public final class eb3 {
    public final String a;
    public final np4 b;
    public final np4 c;
    public final byte d;
    public final int e;

    public eb3(String str, np4 np4Var, np4 np4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        kze.f(z);
        kze.f(!TextUtils.isEmpty(str));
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
            if (obj != null && eb3.class == obj.getClass()) {
                eb3 eb3Var = (eb3) obj;
                if (this.d == eb3Var.d && this.e == eb3Var.e && this.a.equals(eb3Var.a) && this.b.equals(eb3Var.b) && this.c.equals(eb3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int j = ht2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + j) * 31);
    }
}
