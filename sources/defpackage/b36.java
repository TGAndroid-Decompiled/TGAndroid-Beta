package defpackage;

import android.graphics.Insets;
public final class b36 {
    public static final b36 e = new b36(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public b36(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static b36 a(b36 b36Var, b36 b36Var2) {
        return b(Math.max(b36Var.a, b36Var2.a), Math.max(b36Var.b, b36Var2.b), Math.max(b36Var.c, b36Var2.c), Math.max(b36Var.d, b36Var2.d));
    }

    public static b36 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new b36(i, i2, i3, i4);
    }

    public static b36 c(Insets insets) {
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
        return ue.u(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b36.class != obj.getClass()) {
            return false;
        }
        b36 b36Var = (b36) obj;
        if (this.d == b36Var.d && this.a == b36Var.a && this.c == b36Var.c && this.b == b36Var.b) {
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
