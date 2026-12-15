package defpackage;

import android.graphics.Insets;
public final class uw5 {
    public static final uw5 e = new uw5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public uw5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static uw5 a(uw5 uw5Var, uw5 uw5Var2) {
        return b(Math.max(uw5Var.a, uw5Var2.a), Math.max(uw5Var.b, uw5Var2.b), Math.max(uw5Var.c, uw5Var2.c), Math.max(uw5Var.d, uw5Var2.d));
    }

    public static uw5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new uw5(i, i2, i3, i4);
    }

    public static uw5 c(Insets insets) {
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
        return td.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uw5.class != obj.getClass()) {
            return false;
        }
        uw5 uw5Var = (uw5) obj;
        if (this.d == uw5Var.d && this.a == uw5Var.a && this.c == uw5Var.c && this.b == uw5Var.b) {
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
