package defpackage;

import android.graphics.Insets;
public final class nu5 {
    public static final nu5 e = new nu5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public nu5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static nu5 a(nu5 nu5Var, nu5 nu5Var2) {
        return b(Math.max(nu5Var.a, nu5Var2.a), Math.max(nu5Var.b, nu5Var2.b), Math.max(nu5Var.c, nu5Var2.c), Math.max(nu5Var.d, nu5Var2.d));
    }

    public static nu5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new nu5(i, i2, i3, i4);
    }

    public static nu5 c(Insets insets) {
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
        return es.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nu5.class != obj.getClass()) {
            return false;
        }
        nu5 nu5Var = (nu5) obj;
        if (this.d == nu5Var.d && this.a == nu5Var.a && this.c == nu5Var.c && this.b == nu5Var.b) {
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
