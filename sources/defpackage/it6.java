package defpackage;

import android.text.TextUtils;
public final class it6 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public it6(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && obj.getClass() == it6.class) {
                it6 it6Var = (it6) obj;
                if (TextUtils.equals(this.a, it6Var.a) && this.b == it6Var.b && this.c == it6Var.c) {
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
        int h = zu2.h(31, 31, this.a);
        int i2 = 1237;
        if (this.b) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (h + i) * 31;
        if (this.c) {
            i2 = 1231;
        }
        return i3 + i2;
    }
}
