package defpackage;

import android.text.TextUtils;
public final class l07 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public l07(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && obj.getClass() == l07.class) {
                l07 l07Var = (l07) obj;
                if (TextUtils.equals(this.a, l07Var.a) && this.b == l07Var.b && this.c == l07Var.c) {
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
        int k = sw2.k(31, 31, this.a);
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
