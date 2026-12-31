package defpackage;

import android.graphics.Insets;
public final class ut5 {
    public static final ut5 e = new ut5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public ut5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static ut5 a(ut5 ut5Var, ut5 ut5Var2) {
        return b(Math.max(ut5Var.a, ut5Var2.a), Math.max(ut5Var.b, ut5Var2.b), Math.max(ut5Var.c, ut5Var2.c), Math.max(ut5Var.d, ut5Var2.d));
    }

    public static ut5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new ut5(i, i2, i3, i4);
    }

    public static ut5 c(Insets insets) {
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
        return re.u(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ut5.class != obj.getClass()) {
            return false;
        }
        ut5 ut5Var = (ut5) obj;
        if (this.d == ut5Var.d && this.a == ut5Var.a && this.c == ut5Var.c && this.b == ut5Var.b) {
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
