package defpackage;

import java.io.IOException;
public final class uc3 {
    public final x41 a;
    public final rj9 b;
    public final gi0 c;
    public final q83 d;
    public final long e;
    public final long f;

    public uc3(long j, rj9 rj9Var, gi0 gi0Var, x41 x41Var, long j2, q83 q83Var) {
        this.e = j;
        this.b = rj9Var;
        this.c = gi0Var;
        this.f = j2;
        this.a = x41Var;
        this.d = q83Var;
    }

    public final uc3 a(long j, rj9 rj9Var) {
        long D;
        long j2;
        q83 b = this.b.b();
        q83 b2 = rj9Var.b();
        if (b != null && b2 != null && b.J() && b.S(j) != 0 && b2.S(j) != 0) {
            long S = b.S(j);
            long P = b.P();
            long e = b.e(P);
            long j3 = S + P;
            long j4 = j3 - 1;
            long j5 = b.j(j4, j) + b.e(j4);
            long P2 = b2.P();
            long e2 = b2.e(P2);
            int i = (j5 > e2 ? 1 : (j5 == e2 ? 0 : -1));
            long j6 = this.f;
            if (i == 0) {
                j2 = (j3 - P2) + j6;
            } else if (i >= 0) {
                if (e2 < e) {
                    D = j6 - (b2.D(e, j) - P);
                } else {
                    D = (b.D(e2, j) - P2) + j6;
                }
                j2 = D;
            } else {
                throw new IOException();
            }
            return new uc3(j, rj9Var, this.c, this.a, j2, b2);
        }
        return new uc3(j, rj9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        q83 q83Var = this.d;
        q83Var.getClass();
        long j2 = this.e;
        q83Var.getClass();
        return (q83Var.U(j2, j) + (q83Var.l(j2, j) + this.f)) - 1;
    }

    public final long c() {
        q83 q83Var = this.d;
        q83Var.getClass();
        return q83Var.S(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        q83 q83Var = this.d;
        q83Var.getClass();
        return q83Var.j(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        q83 q83Var = this.d;
        q83Var.getClass();
        return q83Var.e(j - this.f);
    }

    public final boolean f(long j, long j2) {
        q83 q83Var = this.d;
        q83Var.getClass();
        if (!q83Var.J() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
