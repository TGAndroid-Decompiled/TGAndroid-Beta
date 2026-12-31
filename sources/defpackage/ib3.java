package defpackage;

import java.io.IOException;
public final class ib3 {
    public final u41 a;
    public final ig9 b;
    public final qi0 c;
    public final v63 d;
    public final long e;
    public final long f;

    public ib3(long j, ig9 ig9Var, qi0 qi0Var, u41 u41Var, long j2, v63 v63Var) {
        this.e = j;
        this.b = ig9Var;
        this.c = qi0Var;
        this.f = j2;
        this.a = u41Var;
        this.d = v63Var;
    }

    public final ib3 a(long j, ig9 ig9Var) {
        long y;
        long j2;
        v63 c = this.b.c();
        v63 c2 = ig9Var.c();
        if (c != null && c2 != null && c.F() && c.q0(j) != 0 && c2.q0(j) != 0) {
            long q0 = c.q0(j);
            long g0 = c.g0();
            long a = c.a(g0);
            long j3 = q0 + g0;
            long j4 = j3 - 1;
            long m = c.m(j4, j) + c.a(j4);
            long g02 = c2.g0();
            long a2 = c2.a(g02);
            int i = (m > a2 ? 1 : (m == a2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - g02) + j5;
            } else if (i >= 0) {
                if (a2 < a) {
                    y = j5 - (c2.y(a, j) - g0);
                } else {
                    y = (c.y(a2, j) - g02) + j5;
                }
                j2 = y;
            } else {
                throw new IOException();
            }
            return new ib3(j, ig9Var, this.c, this.a, j2, c2);
        }
        return new ib3(j, ig9Var, this.c, this.a, this.f, c2);
    }

    public final long b(long j) {
        v63 v63Var = this.d;
        v63Var.getClass();
        long j2 = this.e;
        v63Var.getClass();
        return (v63Var.r0(j2, j) + (v63Var.n(j2, j) + this.f)) - 1;
    }

    public final long c() {
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.q0(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.m(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        v63 v63Var = this.d;
        v63Var.getClass();
        return v63Var.a(j - this.f);
    }

    public final boolean f(long j, long j2) {
        v63 v63Var = this.d;
        v63Var.getClass();
        if (!v63Var.F() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
