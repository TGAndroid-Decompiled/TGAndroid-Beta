package defpackage;

import java.io.EOFException;
public final class p78 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final te8 g = new te8(255);

    public final boolean a(pg3 pg3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        te8 te8Var = this.g;
        te8Var.K(27);
        try {
            z2 = pg3Var.e(te8Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && te8Var.C() == 1332176723) {
            if (te8Var.A() != 0) {
                if (!z) {
                    throw we8.d("unsupported bit stream revision");
                }
            } else {
                this.a = te8Var.A();
                this.b = te8Var.p();
                te8Var.r();
                te8Var.r();
                te8Var.r();
                ?? A = te8Var.A();
                this.c = A;
                this.d = A + 27;
                te8Var.K(A);
                try {
                    z3 = pg3Var.e(te8Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = te8Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.pg3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p78.b(pg3, long):boolean");
    }
}
