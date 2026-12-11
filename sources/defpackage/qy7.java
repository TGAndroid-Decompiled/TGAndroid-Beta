package defpackage;

import java.io.EOFException;
public final class qy7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final o58 g = new o58(255);

    public final boolean a(kd3 kd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        o58 o58Var = this.g;
        o58Var.K(27);
        try {
            z2 = kd3Var.d(o58Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && o58Var.C() == 1332176723) {
            if (o58Var.A() != 0) {
                if (!z) {
                    throw r58.d("unsupported bit stream revision");
                }
            } else {
                this.a = o58Var.A();
                this.b = o58Var.p();
                o58Var.r();
                o58Var.r();
                o58Var.r();
                ?? A = o58Var.A();
                this.c = A;
                this.d = A + 27;
                o58Var.K(A);
                try {
                    z3 = kd3Var.d(o58Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = o58Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.kd3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy7.b(kd3, long):boolean");
    }
}
