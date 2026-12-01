package defpackage;

import java.io.EOFException;
public final class rv7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final m28 g = new m28(255);

    public final boolean a(ic3 ic3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        m28 m28Var = this.g;
        m28Var.K(27);
        try {
            z2 = ic3Var.d(m28Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && m28Var.C() == 1332176723) {
            if (m28Var.A() != 0) {
                if (!z) {
                    throw p28.d("unsupported bit stream revision");
                }
            } else {
                this.a = m28Var.A();
                this.b = m28Var.p();
                m28Var.r();
                m28Var.r();
                m28Var.r();
                ?? A = m28Var.A();
                this.c = A;
                this.d = A + 27;
                m28Var.K(A);
                try {
                    z3 = ic3Var.d(m28Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = m28Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.ic3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv7.b(ic3, long):boolean");
    }
}
