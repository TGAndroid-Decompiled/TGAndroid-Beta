package defpackage;

import android.graphics.Insets;
public final class os5 {
    public static final os5 e = new os5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public os5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static os5 a(os5 os5Var, os5 os5Var2) {
        return b(Math.max(os5Var.a, os5Var2.a), Math.max(os5Var.b, os5Var2.b), Math.max(os5Var.c, os5Var2.c), Math.max(os5Var.d, os5Var2.d));
    }

    public static os5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new os5(i, i2, i3, i4);
    }

    public static os5 c(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public final Insets d() {
        return rr.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || os5.class != obj.getClass()) {
            return false;
        }
        os5 os5Var = (os5) obj;
        if (this.d == os5Var.d && this.a == os5Var.a && this.c == os5Var.c && this.b == os5Var.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
