package defpackage;

import java.io.EOFException;
public final class rx7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final l48 g = new l48(255);

    public final boolean a(bd3 bd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        l48 l48Var = this.g;
        l48Var.K(27);
        try {
            z2 = bd3Var.d(l48Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && l48Var.C() == 1332176723) {
            if (l48Var.A() != 0) {
                if (!z) {
                    throw o48.d("unsupported bit stream revision");
                }
            } else {
                this.a = l48Var.A();
                this.b = l48Var.p();
                l48Var.r();
                l48Var.r();
                l48Var.r();
                ?? A = l48Var.A();
                this.c = A;
                this.d = A + 27;
                l48Var.K(A);
                try {
                    z3 = bd3Var.d(l48Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = l48Var.A();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx7.b(bd3, long):boolean");
    }
}
