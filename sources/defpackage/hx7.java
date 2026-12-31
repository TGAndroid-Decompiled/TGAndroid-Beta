package defpackage;

import java.io.EOFException;
public final class hx7 {
    public final ix7 a = new ix7();
    public final h48 b = new h48(0, new byte[65025]);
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
            ix7 ix7Var = this.a;
            if (i5 >= ix7Var.c) {
                break;
            }
            int[] iArr = ix7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(ec3 ec3Var) {
        boolean z;
        boolean z2;
        int i;
        if (ec3Var != null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        boolean z3 = this.e;
        h48 h48Var = this.b;
        if (z3) {
            this.e = false;
            h48Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            ix7 ix7Var = this.a;
            if (i2 < 0) {
                if (ix7Var.b(ec3Var, -1L) && ix7Var.a(ec3Var, true)) {
                    int i3 = ix7Var.d;
                    if ((ix7Var.a & 1) == 1 && h48Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        ec3Var.j(i3, false);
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
                h48Var.c(h48Var.c + a);
                try {
                    ec3Var.e(h48Var.a, h48Var.c, a, false);
                    h48Var.M(h48Var.c + a);
                    if (ix7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == ix7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
