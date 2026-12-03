package defpackage;

import java.io.IOException;
public final class nc3 {
    public final n41 a;
    public final fh9 b;
    public final vh0 c;
    public final j83 d;
    public final long e;
    public final long f;

    public nc3(long j, fh9 fh9Var, vh0 vh0Var, n41 n41Var, long j2, j83 j83Var) {
        this.e = j;
        this.b = fh9Var;
        this.c = vh0Var;
        this.f = j2;
        this.a = n41Var;
        this.d = j83Var;
    }

    public final nc3 a(long j, fh9 fh9Var) {
        long w;
        long j2;
        j83 b = this.b.b();
        j83 b2 = fh9Var.b();
        if (b != null && b2 != null && b.H() && b.W(j) != 0 && b2.W(j) != 0) {
            long W = b.W(j);
            long Q = b.Q();
            long f = b.f(Q);
            long j3 = W + Q;
            long j4 = j3 - 1;
            long k = b.k(j4, j) + b.f(j4);
            long Q2 = b2.Q();
            long f2 = b2.f(Q2);
            int i = (k > f2 ? 1 : (k == f2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - Q2) + j5;
            } else if (i >= 0) {
                if (f2 < f) {
                    w = j5 - (b2.w(f, j) - Q);
                } else {
                    w = (b.w(f2, j) - Q2) + j5;
                }
                j2 = w;
            } else {
                throw new IOException();
            }
            return new nc3(j, fh9Var, this.c, this.a, j2, b2);
        }
        return new nc3(j, fh9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        j83 j83Var = this.d;
        j83Var.getClass();
        long j2 = this.e;
        j83Var.getClass();
        return (j83Var.Y(j2, j) + (j83Var.l(j2, j) + this.f)) - 1;
    }

    public final long c() {
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.W(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.k(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        j83 j83Var = this.d;
        j83Var.getClass();
        if (!j83Var.H() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
