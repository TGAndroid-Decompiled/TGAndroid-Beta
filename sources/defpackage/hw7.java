package defpackage;

import java.io.EOFException;
public final class hw7 {
    public final iw7 a = new iw7();
    public final d38 b = new d38(0, new byte[65025]);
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
            iw7 iw7Var = this.a;
            if (i5 >= iw7Var.c) {
                break;
            }
            int[] iArr = iw7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(bd3 bd3Var) {
        boolean z;
        boolean z2;
        int i;
        if (bd3Var != null) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        boolean z3 = this.e;
        d38 d38Var = this.b;
        if (z3) {
            this.e = false;
            d38Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            iw7 iw7Var = this.a;
            if (i2 < 0) {
                if (iw7Var.b(bd3Var, -1L) && iw7Var.a(bd3Var, true)) {
                    int i3 = iw7Var.d;
                    if ((iw7Var.a & 1) == 1 && d38Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        bd3Var.l(i3, false);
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
                d38Var.c(d38Var.c + a);
                try {
                    bd3Var.c(d38Var.a, d38Var.c, a, false);
                    d38Var.M(d38Var.c + a);
                    if (iw7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == iw7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
