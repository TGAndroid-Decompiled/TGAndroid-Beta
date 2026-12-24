package defpackage;

import java.io.EOFException;
public final class i18 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final m88 g = new m88(255);

    public final boolean a(sd3 sd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        m88 m88Var = this.g;
        m88Var.K(27);
        try {
            z2 = sd3Var.d(m88Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && m88Var.C() == 1332176723) {
            if (m88Var.A() != 0) {
                if (!z) {
                    throw p88.d("unsupported bit stream revision");
                }
            } else {
                this.a = m88Var.A();
                this.b = m88Var.p();
                m88Var.r();
                m88Var.r();
                m88Var.r();
                ?? A = m88Var.A();
                this.c = A;
                this.d = A + 27;
                m88Var.K(A);
                try {
                    z3 = sd3Var.d(m88Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = m88Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.sd3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i18.b(sd3, long):boolean");
    }
}
