package defpackage;

import android.graphics.Insets;
public final class t26 {
    public static final t26 e = new t26(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public t26(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static t26 a(t26 t26Var, t26 t26Var2) {
        return b(Math.max(t26Var.a, t26Var2.a), Math.max(t26Var.b, t26Var2.b), Math.max(t26Var.c, t26Var2.c), Math.max(t26Var.d, t26Var2.d));
    }

    public static t26 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new t26(i, i2, i3, i4);
    }

    public static t26 c(Insets insets) {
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
        return te.u(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t26.class != obj.getClass()) {
            return false;
        }
        t26 t26Var = (t26) obj;
        if (this.d == t26Var.d && this.a == t26Var.a && this.c == t26Var.c && this.b == t26Var.b) {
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
