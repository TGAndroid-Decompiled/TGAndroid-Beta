package defpackage;

import android.text.TextUtils;
public final class tc6 extends ka {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    public tc6(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static tc6 b(int i, String str) {
        return new tc6(4, 0, i, 0, str);
    }

    public static tc6 c(int i, int i2, String str) {
        return new tc6(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tc6) {
                tc6 tc6Var = (tc6) obj;
                int i = tc6Var.a;
                int i2 = this.a;
                if (i == i2) {
                    if (i2 != 3 || tc6Var.d == this.d) {
                        if (i2 != 5 || tc6Var.f == this.f) {
                            if ((i2 != 3 && i2 != 4) || tc6Var.e == this.e) {
                                if ((i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) && !TextUtils.equals(tc6Var.c, this.c)) {
                                    return false;
                                }
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
