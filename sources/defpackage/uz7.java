package defpackage;

import java.io.EOFException;
public final class uz7 {
    public final vz7 a = new vz7();
    public final v68 b = new v68(0, new byte[65025]);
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
            vz7 vz7Var = this.a;
            if (i5 >= vz7Var.c) {
                break;
            }
            int[] iArr = vz7Var.f;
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
        o7f.p(z);
        boolean z3 = this.e;
        v68 v68Var = this.b;
        if (z3) {
            this.e = false;
            v68Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            vz7 vz7Var = this.a;
            if (i2 < 0) {
                if (vz7Var.b(yd3Var, -1L) && vz7Var.a(yd3Var, true)) {
                    int i3 = vz7Var.d;
                    if ((vz7Var.a & 1) == 1 && v68Var.c == 0) {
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
                v68Var.c(v68Var.c + a);
                try {
                    yd3Var.d(v68Var.a, v68Var.c, a, false);
                    v68Var.M(v68Var.c + a);
                    if (vz7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == vz7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
