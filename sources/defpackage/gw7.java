package defpackage;

import java.io.EOFException;
public final class gw7 {
    public final hw7 a = new hw7();
    public final c38 b = new c38(0, new byte[65025]);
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
            hw7 hw7Var = this.a;
            if (i5 >= hw7Var.c) {
                break;
            }
            int[] iArr = hw7Var.f;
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
        v2f.p(z);
        boolean z3 = this.e;
        c38 c38Var = this.b;
        if (z3) {
            this.e = false;
            c38Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            hw7 hw7Var = this.a;
            if (i2 < 0) {
                if (hw7Var.b(bd3Var, -1L) && hw7Var.a(bd3Var, true)) {
                    int i3 = hw7Var.d;
                    if ((hw7Var.a & 1) == 1 && c38Var.c == 0) {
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
                c38Var.c(c38Var.c + a);
                try {
                    bd3Var.c(c38Var.a, c38Var.c, a, false);
                    c38Var.M(c38Var.c + a);
                    if (hw7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == hw7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
