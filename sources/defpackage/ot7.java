package defpackage;

import java.io.EOFException;
public final class ot7 {
    public final pt7 a = new pt7();
    public final n08 b = new n08(0, new byte[65025]);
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
            pt7 pt7Var = this.a;
            if (i5 >= pt7Var.c) {
                break;
            }
            int[] iArr = pt7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(kc3 kc3Var) {
        boolean z;
        boolean z2;
        int i;
        if (kc3Var != null) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        boolean z3 = this.e;
        n08 n08Var = this.b;
        if (z3) {
            this.e = false;
            n08Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            pt7 pt7Var = this.a;
            if (i2 < 0) {
                if (pt7Var.b(kc3Var, -1L) && pt7Var.a(kc3Var, true)) {
                    int i3 = pt7Var.d;
                    if ((pt7Var.a & 1) == 1 && n08Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        kc3Var.m(i3, false);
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
                n08Var.c(n08Var.c + a);
                try {
                    kc3Var.c(n08Var.a, n08Var.c, a, false);
                    n08Var.M(n08Var.c + a);
                    if (pt7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == pt7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
