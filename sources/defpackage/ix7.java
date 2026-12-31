package defpackage;

import java.io.EOFException;
public final class ix7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final h48 g = new h48(255);

    public final boolean a(ec3 ec3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        h48 h48Var = this.g;
        h48Var.K(27);
        try {
            z2 = ec3Var.f(h48Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && h48Var.C() == 1332176723) {
            if (h48Var.A() != 0) {
                if (!z) {
                    throw k48.d("unsupported bit stream revision");
                }
            } else {
                this.a = h48Var.A();
                this.b = h48Var.p();
                h48Var.r();
                h48Var.r();
                h48Var.r();
                ?? A = h48Var.A();
                this.c = A;
                this.d = A + 27;
                h48Var.K(A);
                try {
                    z3 = ec3Var.f(h48Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = h48Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.ec3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix7.b(ec3, long):boolean");
    }
}
