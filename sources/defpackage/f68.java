package defpackage;

import java.io.EOFException;
public final class f68 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final jd8 g = new jd8(255);

    public final boolean a(tf3 tf3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        jd8 jd8Var = this.g;
        jd8Var.K(27);
        try {
            z2 = tf3Var.l(jd8Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (z) {
                z2 = false;
            } else {
                throw e;
            }
        }
        if (z2 && jd8Var.C() == 1332176723) {
            if (jd8Var.A() != 0) {
                if (!z) {
                    throw md8.d("unsupported bit stream revision");
                }
            } else {
                this.a = jd8Var.A();
                this.b = jd8Var.p();
                jd8Var.r();
                jd8Var.r();
                jd8Var.r();
                ?? A = jd8Var.A();
                this.c = A;
                this.d = A + 27;
                jd8Var.K(A);
                try {
                    z3 = tf3Var.l(jd8Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (z) {
                        z3 = false;
                    } else {
                        throw e2;
                    }
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = jd8Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(defpackage.tf3 r9, long r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f68.b(tf3, long):boolean");
    }
}
