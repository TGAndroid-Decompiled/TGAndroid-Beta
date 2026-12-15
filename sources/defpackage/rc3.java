package defpackage;

import android.text.TextUtils;
public final class rc3 {
    public final String a;
    public final is4 b;
    public final is4 c;
    public final byte d;
    public final int e;

    public rc3(String str, is4 is4Var, is4 is4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        m7f.f(z);
        m7f.f(!TextUtils.isEmpty(str));
        this.a = str;
        is4Var.getClass();
        this.b = is4Var;
        is4Var2.getClass();
        this.c = is4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && rc3.class == obj.getClass()) {
                rc3 rc3Var = (rc3) obj;
                if (this.d == rc3Var.d && this.e == rc3Var.e && this.a.equals(rc3Var.a) && this.b.equals(rc3Var.b) && this.c.equals(rc3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int h = zu2.h((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + h) * 31);
    }
}
