package defpackage;

import java.io.IOException;
public final class tb3 {
    public final a41 a;
    public final mg9 b;
    public final hh0 c;
    public final p73 d;
    public final long e;
    public final long f;

    public tb3(long j, mg9 mg9Var, hh0 hh0Var, a41 a41Var, long j2, p73 p73Var) {
        this.e = j;
        this.b = mg9Var;
        this.c = hh0Var;
        this.f = j2;
        this.a = a41Var;
        this.d = p73Var;
    }

    public final tb3 a(long j, mg9 mg9Var) {
        long K;
        long j2;
        p73 b = this.b.b();
        p73 b2 = mg9Var.b();
        if (b != null && b2 != null && b.U() && b.b0(j) != 0 && b2.b0(j) != 0) {
            long b0 = b.b0(j);
            long Z = b.Z();
            long f = b.f(Z);
            long j3 = b0 + Z;
            long j4 = j3 - 1;
            long j5 = b.j(j4, j) + b.f(j4);
            long Z2 = b2.Z();
            long f2 = b2.f(Z2);
            int i = (j5 > f2 ? 1 : (j5 == f2 ? 0 : -1));
            long j6 = this.f;
            if (i == 0) {
                j2 = (j3 - Z2) + j6;
            } else if (i >= 0) {
                if (f2 < f) {
                    K = j6 - (b2.K(f, j) - Z);
                } else {
                    K = (b.K(f2, j) - Z2) + j6;
                }
                j2 = K;
            } else {
                throw new IOException();
            }
            return new tb3(j, mg9Var, this.c, this.a, j2, b2);
        }
        return new tb3(j, mg9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        p73 p73Var = this.d;
        p73Var.getClass();
        long j2 = this.e;
        p73Var.getClass();
        return (p73Var.g0(j2, j) + (p73Var.l(j2, j) + this.f)) - 1;
    }

    public final long c() {
        p73 p73Var = this.d;
        p73Var.getClass();
        return p73Var.b0(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        p73 p73Var = this.d;
        p73Var.getClass();
        return p73Var.j(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        p73 p73Var = this.d;
        p73Var.getClass();
        return p73Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        p73 p73Var = this.d;
        p73Var.getClass();
        if (!p73Var.U() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
