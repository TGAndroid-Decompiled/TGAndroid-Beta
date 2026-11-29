package defpackage;

import android.graphics.Insets;
public final class gs5 {
    public static final gs5 e = new gs5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public gs5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static gs5 a(gs5 gs5Var, gs5 gs5Var2) {
        return b(Math.max(gs5Var.a, gs5Var2.a), Math.max(gs5Var.b, gs5Var2.b), Math.max(gs5Var.c, gs5Var2.c), Math.max(gs5Var.d, gs5Var2.d));
    }

    public static gs5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new gs5(i, i2, i3, i4);
    }

    public static gs5 c(Insets insets) {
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
        return rs.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gs5.class != obj.getClass()) {
            return false;
        }
        gs5 gs5Var = (gs5) obj;
        if (this.d == gs5Var.d && this.a == gs5Var.a && this.c == gs5Var.c && this.b == gs5Var.b) {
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
