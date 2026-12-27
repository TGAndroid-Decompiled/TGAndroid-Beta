package defpackage;

import java.io.EOFException;
public final class o78 {
    public final p78 a = new p78();
    public final te8 b = new te8(0, new byte[65025]);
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
            p78 p78Var = this.a;
            if (i5 >= p78Var.c) {
                break;
            }
            int[] iArr = p78Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(pg3 pg3Var) {
        boolean z;
        boolean z2;
        int i;
        if (pg3Var != null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        boolean z3 = this.e;
        te8 te8Var = this.b;
        if (z3) {
            this.e = false;
            te8Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            p78 p78Var = this.a;
            if (i2 < 0) {
                if (p78Var.b(pg3Var, -1L) && p78Var.a(pg3Var, true)) {
                    int i3 = p78Var.d;
                    if ((p78Var.a & 1) == 1 && te8Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        pg3Var.j(i3, false);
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
                te8Var.c(te8Var.c + a);
                try {
                    pg3Var.d(te8Var.a, te8Var.c, a, false);
                    te8Var.M(te8Var.c + a);
                    if (p78Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == p78Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
