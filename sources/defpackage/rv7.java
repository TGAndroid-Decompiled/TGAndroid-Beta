package defpackage;

import java.io.EOFException;
public final class rv7 {
    public final sv7 a = new sv7();
    public final n28 b = new n28(0, new byte[65025]);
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
            sv7 sv7Var = this.a;
            if (i5 >= sv7Var.c) {
                break;
            }
            int[] iArr = sv7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(ic3 ic3Var) {
        boolean z;
        boolean z2;
        int i;
        if (ic3Var != null) {
            z = true;
        } else {
            z = false;
        }
        y1f.p(z);
        boolean z3 = this.e;
        n28 n28Var = this.b;
        if (z3) {
            this.e = false;
            n28Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            sv7 sv7Var = this.a;
            if (i2 < 0) {
                if (sv7Var.b(ic3Var, -1L) && sv7Var.a(ic3Var, true)) {
                    int i3 = sv7Var.d;
                    if ((sv7Var.a & 1) == 1 && n28Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        ic3Var.l(i3, false);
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
                n28Var.c(n28Var.c + a);
                try {
                    ic3Var.c(n28Var.a, n28Var.c, a, false);
                    n28Var.M(n28Var.c + a);
                    if (sv7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == sv7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
