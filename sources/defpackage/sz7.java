package defpackage;

import java.io.EOFException;
public final class sz7 {
    public final tz7 a = new tz7();
    public final t68 b = new t68(0, new byte[65025]);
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
            tz7 tz7Var = this.a;
            if (i5 >= tz7Var.c) {
                break;
            }
            int[] iArr = tz7Var.f;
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
        m7f.p(z);
        boolean z3 = this.e;
        t68 t68Var = this.b;
        if (z3) {
            this.e = false;
            t68Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            tz7 tz7Var = this.a;
            if (i2 < 0) {
                if (tz7Var.b(yd3Var, -1L) && tz7Var.a(yd3Var, true)) {
                    int i3 = tz7Var.d;
                    if ((tz7Var.a & 1) == 1 && t68Var.c == 0) {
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
                t68Var.c(t68Var.c + a);
                try {
                    yd3Var.d(t68Var.a, t68Var.c, a, false);
                    t68Var.M(t68Var.c + a);
                    if (tz7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == tz7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
