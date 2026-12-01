package defpackage;

import android.graphics.Insets;
public final class kt5 {
    public static final kt5 e = new kt5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public kt5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static kt5 a(kt5 kt5Var, kt5 kt5Var2) {
        return b(Math.max(kt5Var.a, kt5Var2.a), Math.max(kt5Var.b, kt5Var2.b), Math.max(kt5Var.c, kt5Var2.c), Math.max(kt5Var.d, kt5Var2.d));
    }

    public static kt5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new kt5(i, i2, i3, i4);
    }

    public static kt5 c(Insets insets) {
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
        return qr.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kt5.class != obj.getClass()) {
            return false;
        }
        kt5 kt5Var = (kt5) obj;
        if (this.d == kt5Var.d && this.a == kt5Var.a && this.c == kt5Var.c && this.b == kt5Var.b) {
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
