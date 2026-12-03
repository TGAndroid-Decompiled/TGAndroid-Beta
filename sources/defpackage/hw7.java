package defpackage;

import java.io.EOFException;
public final class hw7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final c38 g = new c38(255);

    public final boolean a(bd3 bd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        c38 c38Var = this.g;
        c38Var.K(27);
        try {
            z2 = bd3Var.d(c38Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && c38Var.C() == 1332176723) {
            if (c38Var.A() != 0) {
                if (!z) {
                    throw f38.d("unsupported bit stream revision");
                }
            } else {
                this.a = c38Var.A();
                this.b = c38Var.p();
                c38Var.r();
                c38Var.r();
                c38Var.r();
                ?? A = c38Var.A();
                this.c = A;
                this.d = A + 27;
                c38Var.K(A);
                try {
                    z3 = bd3Var.d(c38Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = c38Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.bd3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw7.b(bd3, long):boolean");
    }
}
