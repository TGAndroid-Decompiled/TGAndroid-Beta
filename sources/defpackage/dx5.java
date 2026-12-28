package defpackage;

import android.graphics.Insets;
public final class dx5 {
    public static final dx5 e = new dx5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public dx5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static dx5 a(dx5 dx5Var, dx5 dx5Var2) {
        return b(Math.max(dx5Var.a, dx5Var2.a), Math.max(dx5Var.b, dx5Var2.b), Math.max(dx5Var.c, dx5Var2.c), Math.max(dx5Var.d, dx5Var2.d));
    }

    public static dx5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new dx5(i, i2, i3, i4);
    }

    public static dx5 c(Insets insets) {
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
        return pe.u(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dx5.class != obj.getClass()) {
            return false;
        }
        dx5 dx5Var = (dx5) obj;
        if (this.d == dx5Var.d && this.a == dx5Var.a && this.c == dx5Var.c && this.b == dx5Var.b) {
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
