package defpackage;

import android.text.TextUtils;
public final class n96 extends ja {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    public n96(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static n96 b(int i, String str) {
        return new n96(4, 0, i, 0, str);
    }

    public static n96 c(int i, int i2, String str) {
        return new n96(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof n96) {
                n96 n96Var = (n96) obj;
                int i = n96Var.a;
                int i2 = this.a;
                if (i == i2) {
                    if (i2 != 3 || n96Var.d == this.d) {
                        if (i2 != 5 || n96Var.f == this.f) {
                            if ((i2 != 3 && i2 != 4) || n96Var.e == this.e) {
                                if ((i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) && !TextUtils.equals(n96Var.c, this.c)) {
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
