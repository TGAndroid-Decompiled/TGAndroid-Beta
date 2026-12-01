package defpackage;

import java.io.EOFException;
public final class qv7 {
    public final rv7 a = new rv7();
    public final m28 b = new m28(0, new byte[65025]);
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
            rv7 rv7Var = this.a;
            if (i5 >= rv7Var.c) {
                break;
            }
            int[] iArr = rv7Var.f;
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
        x1f.p(z);
        boolean z3 = this.e;
        m28 m28Var = this.b;
        if (z3) {
            this.e = false;
            m28Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            rv7 rv7Var = this.a;
            if (i2 < 0) {
                if (rv7Var.b(ic3Var, -1L) && rv7Var.a(ic3Var, true)) {
                    int i3 = rv7Var.d;
                    if ((rv7Var.a & 1) == 1 && m28Var.c == 0) {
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
                m28Var.c(m28Var.c + a);
                try {
                    ic3Var.c(m28Var.a, m28Var.c, a, false);
                    m28Var.M(m28Var.c + a);
                    if (rv7Var.f[i4 - 1] != 255) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == rv7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
