package defpackage;

import java.io.EOFException;
public final class nv7 {
    public final ov7 a = new ov7();
    public final j28 b = new j28(0, new byte[65025]);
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
            ov7 ov7Var = this.a;
            if (i5 >= ov7Var.c) {
                break;
            }
            int[] iArr = ov7Var.f;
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
        u1f.p(z);
        boolean z3 = this.e;
        j28 j28Var = this.b;
        if (z3) {
            this.e = false;
            j28Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            ov7 ov7Var = this.a;
            if (i2 < 0) {
                if (ov7Var.b(ic3Var, -1L) && ov7Var.a(ic3Var, true)) {
                    int i3 = ov7Var.d;
                    if ((ov7Var.a & 1) == 1 && j28Var.c == 0) {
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
                j28Var.c(j28Var.c + a);
                try {
                    ic3Var.c(j28Var.a, j28Var.c, a, false);
                    j28Var.M(j28Var.c + a);
                    if (ov7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == ov7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
