package defpackage;

import android.text.TextUtils;
public final class uu6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public uu6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && obj.getClass() == uu6.class) {
                uu6 uu6Var = (uu6) obj;
                if (TextUtils.equals(this.a, uu6Var.a) && this.b == uu6Var.b && this.c == uu6Var.c) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int k = eu2.k(31, 31, this.a);
        int i2 = 1237;
        if (this.b) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (k + i) * 31;
        if (this.c) {
            i2 = 1231;
        }
        return i3 + i2;
    }
}
