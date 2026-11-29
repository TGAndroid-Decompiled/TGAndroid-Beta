package defpackage;

import java.io.IOException;
public final class vb3 {
    public final o41 a;
    public final oe9 b;
    public final xh0 c;
    public final r73 d;
    public final long e;
    public final long f;

    public vb3(long j, oe9 oe9Var, xh0 xh0Var, o41 o41Var, long j2, r73 r73Var) {
        this.e = j;
        this.b = oe9Var;
        this.c = xh0Var;
        this.f = j2;
        this.a = o41Var;
        this.d = r73Var;
    }

    public final vb3 a(long j, oe9 oe9Var) {
        long G;
        long j2;
        r73 b = this.b.b();
        r73 b2 = oe9Var.b();
        if (b != null && b2 != null && b.N() && b.W(j) != 0 && b2.W(j) != 0) {
            long W = b.W(j);
            long T = b.T();
            long f = b.f(T);
            long j3 = W + T;
            long j4 = j3 - 1;
            long k = b.k(j4, j) + b.f(j4);
            long T2 = b2.T();
            long f2 = b2.f(T2);
            int i = (k > f2 ? 1 : (k == f2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - T2) + j5;
            } else if (i >= 0) {
                if (f2 < f) {
                    G = j5 - (b2.G(f, j) - T);
                } else {
                    G = (b.G(f2, j) - T2) + j5;
                }
                j2 = G;
            } else {
                throw new IOException();
            }
            return new vb3(j, oe9Var, this.c, this.a, j2, b2);
        }
        return new vb3(j, oe9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        r73 r73Var = this.d;
        r73Var.getClass();
        long j2 = this.e;
        r73Var.getClass();
        return (r73Var.Z(j2, j) + (r73Var.p(j2, j) + this.f)) - 1;
    }

    public final long c() {
        r73 r73Var = this.d;
        r73Var.getClass();
        return r73Var.W(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        r73 r73Var = this.d;
        r73Var.getClass();
        return r73Var.k(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        r73 r73Var = this.d;
        r73Var.getClass();
        return r73Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        r73 r73Var = this.d;
        r73Var.getClass();
        if (!r73Var.N() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
