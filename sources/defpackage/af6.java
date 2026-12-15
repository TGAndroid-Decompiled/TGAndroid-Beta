package defpackage;

import android.text.TextUtils;
public final class af6 extends na {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    public af6(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static af6 b(int i, String str) {
        return new af6(4, 0, i, 0, str);
    }

    public static af6 c(int i, int i2, String str) {
        return new af6(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof af6) {
                af6 af6Var = (af6) obj;
                int i = af6Var.a;
                int i2 = this.a;
                if (i == i2) {
                    if (i2 != 3 || af6Var.d == this.d) {
                        if (i2 != 5 || af6Var.f == this.f) {
                            if ((i2 != 3 && i2 != 4) || af6Var.e == this.e) {
                                if ((i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) && !TextUtils.equals(af6Var.c, this.c)) {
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
