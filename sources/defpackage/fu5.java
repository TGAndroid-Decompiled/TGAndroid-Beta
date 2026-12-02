package defpackage;

import android.graphics.Insets;
public final class fu5 {
    public static final fu5 e = new fu5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public fu5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static fu5 a(fu5 fu5Var, fu5 fu5Var2) {
        return b(Math.max(fu5Var.a, fu5Var2.a), Math.max(fu5Var.b, fu5Var2.b), Math.max(fu5Var.c, fu5Var2.c), Math.max(fu5Var.d, fu5Var2.d));
    }

    public static fu5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new fu5(i, i2, i3, i4);
    }

    public static fu5 c(Insets insets) {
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
        if (obj == null || fu5.class != obj.getClass()) {
            return false;
        }
        fu5 fu5Var = (fu5) obj;
        if (this.d == fu5Var.d && this.a == fu5Var.a && this.c == fu5Var.c && this.b == fu5Var.b) {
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
