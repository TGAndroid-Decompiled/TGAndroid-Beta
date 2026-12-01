package defpackage;

import android.graphics.Insets;
public final class lt5 {
    public static final lt5 e = new lt5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public lt5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static lt5 a(lt5 lt5Var, lt5 lt5Var2) {
        return b(Math.max(lt5Var.a, lt5Var2.a), Math.max(lt5Var.b, lt5Var2.b), Math.max(lt5Var.c, lt5Var2.c), Math.max(lt5Var.d, lt5Var2.d));
    }

    public static lt5 b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new lt5(i, i2, i3, i4);
    }

    public static lt5 c(Insets insets) {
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
        if (obj == null || lt5.class != obj.getClass()) {
            return false;
        }
        lt5 lt5Var = (lt5) obj;
        if (this.d == lt5Var.d && this.a == lt5Var.a && this.c == lt5Var.c && this.b == lt5Var.b) {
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
