package defpackage;

import java.io.EOFException;
public final class t78 {
    public final u78 a = new u78();
    public final ye8 b = new ye8(0, new byte[65025]);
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
            u78 u78Var = this.a;
            if (i5 >= u78Var.c) {
                break;
            }
            int[] iArr = u78Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(xg3 xg3Var) {
        boolean z;
        boolean z2;
        int i;
        if (xg3Var != null) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        boolean z3 = this.e;
        ye8 ye8Var = this.b;
        if (z3) {
            this.e = false;
            ye8Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            u78 u78Var = this.a;
            if (i2 < 0) {
                if (u78Var.b(xg3Var, -1L) && u78Var.a(xg3Var, true)) {
                    int i3 = u78Var.d;
                    if ((u78Var.a & 1) == 1 && ye8Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        xg3Var.i(i3, false);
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
                ye8Var.c(ye8Var.c + a);
                try {
                    xg3Var.f(ye8Var.a, ye8Var.c, a, false);
                    ye8Var.M(ye8Var.c + a);
                    if (u78Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == u78Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
