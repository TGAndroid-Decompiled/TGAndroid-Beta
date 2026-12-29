package defpackage;

import java.io.EOFException;
public final class q18 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final r88 g = new r88(255);

    public final boolean a(td3 td3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        r88 r88Var = this.g;
        r88Var.K(27);
        try {
            z2 = td3Var.i(r88Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && r88Var.C() == 1332176723) {
            if (r88Var.A() != 0) {
                if (!z) {
                    throw u88.d("unsupported bit stream revision");
                }
            } else {
                this.a = r88Var.A();
                this.b = r88Var.p();
                r88Var.r();
                r88Var.r();
                r88Var.r();
                ?? A = r88Var.A();
                this.c = A;
                this.d = A + 27;
                r88Var.K(A);
                try {
                    z3 = td3Var.i(r88Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = r88Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.td3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q18.b(td3, long):boolean");
    }
}
