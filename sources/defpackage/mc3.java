package defpackage;

import android.text.TextUtils;
public final class mc3 {
    public final String a;
    public final is4 b;
    public final is4 c;
    public final byte d;
    public final int e;

    public mc3(String str, is4 is4Var, is4 is4Var2, int i, int i2) {
        boolean z;
        if (i != 0 && i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        uaf.f(z);
        uaf.f(!TextUtils.isEmpty(str));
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
            if (obj != null && mc3.class == obj.getClass()) {
                mc3 mc3Var = (mc3) obj;
                if (this.d == mc3Var.d && this.e == mc3Var.e && this.a.equals(mc3Var.a) && this.b.equals(mc3Var.b) && this.c.equals(mc3Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int h = xu2.h((((527 + this.d) * 31) + this.e) * 31, 31, this.a);
        return this.c.hashCode() + ((this.b.hashCode() + h) * 31);
    }
}
