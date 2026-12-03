package defpackage;

import java.io.IOException;
public final class mc3 {
    public final m41 a;
    public final eh9 b;
    public final uh0 c;
    public final i83 d;
    public final long e;
    public final long f;

    public mc3(long j, eh9 eh9Var, uh0 uh0Var, m41 m41Var, long j2, i83 i83Var) {
        this.e = j;
        this.b = eh9Var;
        this.c = uh0Var;
        this.f = j2;
        this.a = m41Var;
        this.d = i83Var;
    }

    public final mc3 a(long j, eh9 eh9Var) {
        long w;
        long j2;
        i83 b = this.b.b();
        i83 b2 = eh9Var.b();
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
            return new mc3(j, eh9Var, this.c, this.a, j2, b2);
        }
        return new mc3(j, eh9Var, this.c, this.a, this.f, b2);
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
        if (!i83Var.H() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
