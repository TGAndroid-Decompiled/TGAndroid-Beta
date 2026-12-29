package defpackage;

import java.io.EOFException;
public final class p18 {
    public final q18 a = new q18();
    public final r88 b = new r88(0, new byte[65025]);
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
            q18 q18Var = this.a;
            if (i5 >= q18Var.c) {
                break;
            }
            int[] iArr = q18Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(td3 td3Var) {
        boolean z;
        boolean z2;
        int i;
        if (td3Var != null) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        boolean z3 = this.e;
        r88 r88Var = this.b;
        if (z3) {
            this.e = false;
            r88Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            q18 q18Var = this.a;
            if (i2 < 0) {
                if (q18Var.b(td3Var, -1L) && q18Var.a(td3Var, true)) {
                    int i3 = q18Var.d;
                    if ((q18Var.a & 1) == 1 && r88Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        td3Var.h(i3, false);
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
                r88Var.c(r88Var.c + a);
                try {
                    td3Var.g(r88Var.a, r88Var.c, a, false);
                    r88Var.M(r88Var.c + a);
                    if (q18Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == q18Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
