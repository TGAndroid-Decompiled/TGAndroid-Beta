package defpackage;

import android.text.TextUtils;
public final class sq6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public sq6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && obj.getClass() == sq6.class) {
                sq6 sq6Var = (sq6) obj;
                if (TextUtils.equals(this.a, sq6Var.a) && this.b == sq6Var.b && this.c == sq6Var.c) {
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
        int i2 = zt2.i(31, 31, this.a);
        int i3 = 1237;
        if (this.b) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i4 = (i2 + i) * 31;
        if (this.c) {
            i3 = 1231;
        }
        return i4 + i3;
    }
}
