package defpackage;

import java.io.EOFException;
public final class mu7 {
    public final nu7 a = new nu7();
    public final i18 b = new i18(0, new byte[65025]);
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
            nu7 nu7Var = this.a;
            if (i5 >= nu7Var.c) {
                break;
            }
            int[] iArr = nu7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(ob3 ob3Var) {
        boolean z;
        boolean z2;
        int i;
        if (ob3Var != null) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        boolean z3 = this.e;
        i18 i18Var = this.b;
        if (z3) {
            this.e = false;
            i18Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            nu7 nu7Var = this.a;
            if (i2 < 0) {
                if (nu7Var.b(ob3Var, -1L) && nu7Var.a(ob3Var, true)) {
                    int i3 = nu7Var.d;
                    if ((nu7Var.a & 1) == 1 && i18Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        ob3Var.m(i3, false);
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
                i18Var.c(i18Var.c + a);
                try {
                    ob3Var.c(i18Var.a, i18Var.c, a, false);
                    i18Var.M(i18Var.c + a);
                    if (nu7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == nu7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
