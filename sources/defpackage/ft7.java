package defpackage;

import java.io.EOFException;
public final class ft7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final b08 g = new b08(255);

    public final boolean a(lb3 lb3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        b08 b08Var = this.g;
        b08Var.K(27);
        try {
            z2 = lb3Var.d(b08Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && b08Var.C() == 1332176723) {
            if (b08Var.A() != 0) {
                if (!z) {
                    throw e08.d("unsupported bit stream revision");
                }
            } else {
                this.a = b08Var.A();
                this.b = b08Var.p();
                b08Var.r();
                b08Var.r();
                b08Var.r();
                ?? A = b08Var.A();
                this.c = A;
                this.d = A + 27;
                b08Var.K(A);
                try {
                    z3 = lb3Var.d(b08Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = b08Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.lb3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft7.b(lb3, long):boolean");
    }
}
