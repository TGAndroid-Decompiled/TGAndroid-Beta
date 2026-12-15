package defpackage;

import java.io.EOFException;
public final class oz7 {
    public final pz7 a = new pz7();
    public final p68 b = new p68(0, new byte[65025]);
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
            pz7 pz7Var = this.a;
            if (i5 >= pz7Var.c) {
                break;
            }
            int[] iArr = pz7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(yd3 yd3Var) {
        boolean z;
        boolean z2;
        int i;
        if (yd3Var != null) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z);
        boolean z3 = this.e;
        p68 p68Var = this.b;
        if (z3) {
            this.e = false;
            p68Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            pz7 pz7Var = this.a;
            if (i2 < 0) {
                if (pz7Var.b(yd3Var, -1L) && pz7Var.a(yd3Var, true)) {
                    int i3 = pz7Var.d;
                    if ((pz7Var.a & 1) == 1 && p68Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        yd3Var.l(i3, false);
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
                p68Var.c(p68Var.c + a);
                try {
                    yd3Var.d(p68Var.a, p68Var.c, a, false);
                    p68Var.M(p68Var.c + a);
                    if (pz7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == pz7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
