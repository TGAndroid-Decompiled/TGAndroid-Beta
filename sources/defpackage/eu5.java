package defpackage;

import android.graphics.Insets;
public final class eu5 {
    public static final eu5 e = new eu5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public eu5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static eu5 a(eu5 eu5Var, eu5 eu5Var2) {
        return b(Math.max(eu5Var.a, eu5Var2.a), Math.max(eu5Var.b, eu5Var2.b), Math.max(eu5Var.c, eu5Var2.c), Math.max(eu5Var.d, eu5Var2.d));
    }

    public static eu5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new eu5(i, i2, i3, i4);
    }

    public static eu5 c(Insets insets) {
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
        return ds.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eu5.class != obj.getClass()) {
            return false;
        }
        eu5 eu5Var = (eu5) obj;
        if (this.d == eu5Var.d && this.a == eu5Var.a && this.c == eu5Var.c && this.b == eu5Var.b) {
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
