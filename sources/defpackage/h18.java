package defpackage;

import java.io.EOFException;
public final class h18 {
    public final i18 a = new i18();
    public final m88 b = new m88(0, new byte[65025]);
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
            i18 i18Var = this.a;
            if (i5 >= i18Var.c) {
                break;
            }
            int[] iArr = i18Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(sd3 sd3Var) {
        boolean z;
        boolean z2;
        int i;
        if (sd3Var != null) {
            z = true;
        } else {
            z = false;
        }
        vaf.p(z);
        boolean z3 = this.e;
        m88 m88Var = this.b;
        if (z3) {
            this.e = false;
            m88Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            i18 i18Var = this.a;
            if (i2 < 0) {
                if (i18Var.b(sd3Var, -1L) && i18Var.a(sd3Var, true)) {
                    int i3 = i18Var.d;
                    if ((i18Var.a & 1) == 1 && m88Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        sd3Var.m(i3, false);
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
                m88Var.c(m88Var.c + a);
                try {
                    sd3Var.c(m88Var.a, m88Var.c, a, false);
                    m88Var.M(m88Var.c + a);
                    if (i18Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == i18Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
