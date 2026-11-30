package defpackage;

import android.graphics.Insets;
public final class lr5 {
    public static final lr5 e = new lr5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public lr5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static lr5 a(lr5 lr5Var, lr5 lr5Var2) {
        return b(Math.max(lr5Var.a, lr5Var2.a), Math.max(lr5Var.b, lr5Var2.b), Math.max(lr5Var.c, lr5Var2.c), Math.max(lr5Var.d, lr5Var2.d));
    }

    public static lr5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new lr5(i, i2, i3, i4);
    }

    public static lr5 c(Insets insets) {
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
        if (obj == null || lr5.class != obj.getClass()) {
            return false;
        }
        lr5 lr5Var = (lr5) obj;
        if (this.d == lr5Var.d && this.a == lr5Var.a && this.c == lr5Var.c && this.b == lr5Var.b) {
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
