package defpackage;

import java.io.EOFException;
public final class pt7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final n08 g = new n08(255);

    public final boolean a(kc3 kc3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        n08 n08Var = this.g;
        n08Var.K(27);
        try {
            z2 = kc3Var.d(n08Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && n08Var.C() == 1332176723) {
            if (n08Var.A() != 0) {
                if (!z) {
                    throw q08.d("unsupported bit stream revision");
                }
            } else {
                this.a = n08Var.A();
                this.b = n08Var.p();
                n08Var.r();
                n08Var.r();
                n08Var.r();
                ?? A = n08Var.A();
                this.c = A;
                this.d = A + 27;
                n08Var.K(A);
                try {
                    z3 = kc3Var.d(n08Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = n08Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.kc3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt7.b(kc3, long):boolean");
    }
}
