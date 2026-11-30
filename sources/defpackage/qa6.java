package defpackage;

import android.text.TextUtils;
public final class qa6 extends ka {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    public qa6(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static qa6 b(int i, String str) {
        return new qa6(4, 0, i, 0, str);
    }

    public static qa6 c(int i, int i2, String str) {
        return new qa6(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qa6) {
                qa6 qa6Var = (qa6) obj;
                int i = qa6Var.a;
                int i2 = this.a;
                if (i == i2) {
                    if (i2 != 3 || qa6Var.d == this.d) {
                        if (i2 != 5 || qa6Var.f == this.f) {
                            if ((i2 != 3 && i2 != 4) || qa6Var.e == this.e) {
                                if ((i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) && !TextUtils.equals(qa6Var.c, this.c)) {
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
