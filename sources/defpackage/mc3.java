package defpackage;

import java.io.IOException;
public final class mc3 {
    public final n41 a;
    public final li9 b;
    public final vh0 c;
    public final i83 d;
    public final long e;
    public final long f;

    public mc3(long j, li9 li9Var, vh0 vh0Var, n41 n41Var, long j2, i83 i83Var) {
        this.e = j;
        this.b = li9Var;
        this.c = vh0Var;
        this.f = j2;
        this.a = n41Var;
        this.d = i83Var;
    }

    public final mc3 a(long j, li9 li9Var) {
        long C;
        long j2;
        i83 b = this.b.b();
        i83 b2 = li9Var.b();
        if (b != null && b2 != null && b.N() && b.W(j) != 0 && b2.W(j) != 0) {
            long W = b.W(j);
            long S = b.S();
            long f = b.f(S);
            long j3 = W + S;
            long j4 = j3 - 1;
            long k = b.k(j4, j) + b.f(j4);
            long S2 = b2.S();
            long f2 = b2.f(S2);
            int i = (k > f2 ? 1 : (k == f2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - S2) + j5;
            } else if (i >= 0) {
                if (f2 < f) {
                    C = j5 - (b2.C(f, j) - S);
                } else {
                    C = (b.C(f2, j) - S2) + j5;
                }
                j2 = C;
            } else {
                throw new IOException();
            }
            return new mc3(j, li9Var, this.c, this.a, j2, b2);
        }
        return new mc3(j, li9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        i83 i83Var = this.d;
        i83Var.getClass();
        long j2 = this.e;
        i83Var.getClass();
        return (i83Var.Y(j2, j) + (i83Var.l(j2, j) + this.f)) - 1;
    }

    public final long c() {
        i83 i83Var = this.d;
        i83Var.getClass();
        return i83Var.W(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        i83 i83Var = this.d;
        i83Var.getClass();
        return i83Var.k(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        i83 i83Var = this.d;
        i83Var.getClass();
        return i83Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        i83 i83Var = this.d;
        i83Var.getClass();
        if (!i83Var.N() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
