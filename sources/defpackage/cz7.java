package defpackage;

import java.io.EOFException;
public final class cz7 {
    public final dz7 a = new dz7();
    public final z58 b = new z58(0, new byte[65025]);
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
            dz7 dz7Var = this.a;
            if (i5 >= dz7Var.c) {
                break;
            }
            int[] iArr = dz7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(md3 md3Var) {
        boolean z;
        boolean z2;
        int i;
        if (md3Var != null) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        boolean z3 = this.e;
        z58 z58Var = this.b;
        if (z3) {
            this.e = false;
            z58Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            dz7 dz7Var = this.a;
            if (i2 < 0) {
                if (dz7Var.b(md3Var, -1L) && dz7Var.a(md3Var, true)) {
                    int i3 = dz7Var.d;
                    if ((dz7Var.a & 1) == 1 && z58Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        md3Var.l(i3, false);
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
                z58Var.c(z58Var.c + a);
                try {
                    md3Var.c(z58Var.a, z58Var.c, a, false);
                    z58Var.M(z58Var.c + a);
                    if (dz7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == dz7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
