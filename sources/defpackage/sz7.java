package defpackage;

import java.io.EOFException;
public final class sz7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final s68 g = new s68(255);

    public final boolean a(yd3 yd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        s68 s68Var = this.g;
        s68Var.K(27);
        try {
            z2 = yd3Var.f(s68Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && s68Var.C() == 1332176723) {
            if (s68Var.A() != 0) {
                if (!z) {
                    throw v68.d("unsupported bit stream revision");
                }
            } else {
                this.a = s68Var.A();
                this.b = s68Var.p();
                s68Var.r();
                s68Var.r();
                s68Var.r();
                ?? A = s68Var.A();
                this.c = A;
                this.d = A + 27;
                s68Var.K(A);
                try {
                    z3 = yd3Var.f(s68Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = s68Var.A();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz7.b(yd3, long):boolean");
    }
}
