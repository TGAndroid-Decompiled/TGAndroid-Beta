package defpackage;

import java.io.EOFException;
public final class pz7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final p68 g = new p68(255);

    public final boolean a(yd3 yd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        p68 p68Var = this.g;
        p68Var.K(27);
        try {
            z2 = yd3Var.f(p68Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && p68Var.C() == 1332176723) {
            if (p68Var.A() != 0) {
                if (!z) {
                    throw s68.d("unsupported bit stream revision");
                }
            } else {
                this.a = p68Var.A();
                this.b = p68Var.p();
                p68Var.r();
                p68Var.r();
                p68Var.r();
                ?? A = p68Var.A();
                this.c = A;
                this.d = A + 27;
                p68Var.K(A);
                try {
                    z3 = yd3Var.f(p68Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = p68Var.A();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz7.b(yd3, long):boolean");
    }
}
