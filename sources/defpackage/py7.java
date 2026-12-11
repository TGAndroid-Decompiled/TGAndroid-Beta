package defpackage;

import java.io.EOFException;
public final class py7 {
    public final qy7 a = new qy7();
    public final o58 b = new o58(0, new byte[65025]);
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
            qy7 qy7Var = this.a;
            if (i5 >= qy7Var.c) {
                break;
            }
            int[] iArr = qy7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(kd3 kd3Var) {
        boolean z;
        boolean z2;
        int i;
        if (kd3Var != null) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        boolean z3 = this.e;
        o58 o58Var = this.b;
        if (z3) {
            this.e = false;
            o58Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            qy7 qy7Var = this.a;
            if (i2 < 0) {
                if (qy7Var.b(kd3Var, -1L) && qy7Var.a(kd3Var, true)) {
                    int i3 = qy7Var.d;
                    if ((qy7Var.a & 1) == 1 && o58Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        kd3Var.l(i3, false);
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
                o58Var.c(o58Var.c + a);
                try {
                    kd3Var.c(o58Var.a, o58Var.c, a, false);
                    o58Var.M(o58Var.c + a);
                    if (qy7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == qy7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
