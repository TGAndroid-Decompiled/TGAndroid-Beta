package defpackage;

import java.io.EOFException;
public final class et7 {
    public final ft7 a = new ft7();
    public final b08 b = new b08(0, new byte[65025]);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            ft7 ft7Var = this.a;
            if (i5 >= ft7Var.c) {
                break;
            }
            int[] iArr = ft7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(lb3 lb3Var) {
        boolean z;
        boolean z2;
        int i;
        if (lb3Var != null) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        boolean z3 = this.e;
        b08 b08Var = this.b;
        if (z3) {
            this.e = false;
            b08Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            ft7 ft7Var = this.a;
            if (i2 < 0) {
                if (ft7Var.b(lb3Var, -1L) && ft7Var.a(lb3Var, true)) {
                    int i3 = ft7Var.d;
                    if ((ft7Var.a & 1) == 1 && b08Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        lb3Var.m(i3, false);
                        this.c = i;
                        i2 = i;
                    } catch (EOFException unused) {
                        return false;
                    }
                }
                return false;
            }
            int a = a(i2);
            int i4 = this.c + this.d;
            if (a > 0) {
                b08Var.c(b08Var.c + a);
                try {
                    lb3Var.c(b08Var.a, b08Var.c, a, false);
                    b08Var.M(b08Var.c + a);
                    if (ft7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == ft7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
