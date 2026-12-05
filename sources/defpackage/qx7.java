package defpackage;

import java.io.EOFException;
public final class qx7 {
    public final rx7 a = new rx7();
    public final l48 b = new l48(0, new byte[65025]);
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
            rx7 rx7Var = this.a;
            if (i5 >= rx7Var.c) {
                break;
            }
            int[] iArr = rx7Var.f;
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
        q4f.p(z);
        boolean z3 = this.e;
        l48 l48Var = this.b;
        if (z3) {
            this.e = false;
            l48Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            rx7 rx7Var = this.a;
            if (i2 < 0) {
                if (rx7Var.b(bd3Var, -1L) && rx7Var.a(bd3Var, true)) {
                    int i3 = rx7Var.d;
                    if ((rx7Var.a & 1) == 1 && l48Var.c == 0) {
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
                l48Var.c(l48Var.c + a);
                try {
                    bd3Var.c(l48Var.a, l48Var.c, a, false);
                    l48Var.M(l48Var.c + a);
                    if (rx7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == rx7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
