package defpackage;

import java.io.IOException;
public final class dd3 {
    public final u41 a;
    public final tm9 b;
    public final gi0 c;
    public final z83 d;
    public final long e;
    public final long f;

    public dd3(long j, tm9 tm9Var, gi0 gi0Var, u41 u41Var, long j2, z83 z83Var) {
        this.e = j;
        this.b = tm9Var;
        this.c = gi0Var;
        this.f = j2;
        this.a = u41Var;
        this.d = z83Var;
    }

    public final dd3 a(long j, tm9 tm9Var) {
        long K0;
        long j2;
        z83 c = this.b.c();
        z83 c2 = tm9Var.c();
        if (c != null && c2 != null && c.I1() && c.l2(j) != 0 && c2.l2(j) != 0) {
            long l2 = c.l2(j);
            long c22 = c.c2();
            long a = c.a(c22);
            long j3 = l2 + c22;
            long j4 = j3 - 1;
            long x = c.x(j4, j) + c.a(j4);
            long c23 = c2.c2();
            long a2 = c2.a(c23);
            int i = (x > a2 ? 1 : (x == a2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - c23) + j5;
            } else if (i >= 0) {
                if (a2 < a) {
                    K0 = j5 - (c2.K0(a, j) - c22);
                } else {
                    K0 = (c.K0(a2, j) - c23) + j5;
                }
                j2 = K0;
            } else {
                throw new IOException();
            }
            return new dd3(j, tm9Var, this.c, this.a, j2, c2);
        }
        return new dd3(j, tm9Var, this.c, this.a, this.f, c2);
    }

    public final long b(long j) {
        z83 z83Var = this.d;
        z83Var.getClass();
        long j2 = this.e;
        z83Var.getClass();
        return (z83Var.n2(j2, j) + (z83Var.I(j2, j) + this.f)) - 1;
    }

    public final long c() {
        z83 z83Var = this.d;
        z83Var.getClass();
        return z83Var.l2(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        z83 z83Var = this.d;
        z83Var.getClass();
        return z83Var.x(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        z83 z83Var = this.d;
        z83Var.getClass();
        return z83Var.a(j - this.f);
    }

    public final boolean f(long j, long j2) {
        z83 z83Var = this.d;
        z83Var.getClass();
        if (!z83Var.I1() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
