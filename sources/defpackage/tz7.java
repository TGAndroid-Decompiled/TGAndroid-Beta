package defpackage;

import java.io.EOFException;
public final class tz7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final t68 g = new t68(255);

    public final boolean a(yd3 yd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        t68 t68Var = this.g;
        t68Var.K(27);
        try {
            z2 = yd3Var.f(t68Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && t68Var.C() == 1332176723) {
            if (t68Var.A() != 0) {
                if (!z) {
                    throw w68.d("unsupported bit stream revision");
                }
            } else {
                this.a = t68Var.A();
                this.b = t68Var.p();
                t68Var.r();
                t68Var.r();
                t68Var.r();
                ?? A = t68Var.A();
                this.c = A;
                this.d = A + 27;
                t68Var.K(A);
                try {
                    z3 = yd3Var.f(t68Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = t68Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.yd3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz7.b(yd3, long):boolean");
    }
}
