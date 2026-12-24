package defpackage;

import java.io.EOFException;
public final class u78 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final ye8 g = new ye8(255);

    public final boolean a(xg3 xg3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        ye8 ye8Var = this.g;
        ye8Var.K(27);
        try {
            z2 = xg3Var.h(ye8Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && ye8Var.C() == 1332176723) {
            if (ye8Var.A() != 0) {
                if (!z) {
                    throw bf8.d("unsupported bit stream revision");
                }
            } else {
                this.a = ye8Var.A();
                this.b = ye8Var.p();
                ye8Var.r();
                ye8Var.r();
                ye8Var.r();
                ?? A = ye8Var.A();
                this.c = A;
                this.d = A + 27;
                ye8Var.K(A);
                try {
                    z3 = xg3Var.h(ye8Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = ye8Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.xg3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u78.b(xg3, long):boolean");
    }
}
