package defpackage;

import java.io.EOFException;
public final class dz7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final z58 g = new z58(255);

    public final boolean a(md3 md3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        z58 z58Var = this.g;
        z58Var.K(27);
        try {
            z2 = md3Var.d(z58Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && z58Var.C() == 1332176723) {
            if (z58Var.A() != 0) {
                if (!z) {
                    throw c68.d("unsupported bit stream revision");
                }
            } else {
                this.a = z58Var.A();
                this.b = z58Var.p();
                z58Var.r();
                z58Var.r();
                z58Var.r();
                ?? A = z58Var.A();
                this.c = A;
                this.d = A + 27;
                z58Var.K(A);
                try {
                    z3 = md3Var.d(z58Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = z58Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.md3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.b(md3, long):boolean");
    }
}
