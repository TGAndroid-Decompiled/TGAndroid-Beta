package defpackage;

import java.io.IOException;
public final class id3 {
    public final x41 a;
    public final wk9 b;
    public final gi0 c;
    public final e93 d;
    public final long e;
    public final long f;

    public id3(long j, wk9 wk9Var, gi0 gi0Var, x41 x41Var, long j2, e93 e93Var) {
        this.e = j;
        this.b = wk9Var;
        this.c = gi0Var;
        this.f = j2;
        this.a = x41Var;
        this.d = e93Var;
    }

    public final id3 a(long j, wk9 wk9Var) {
        long A0;
        long j2;
        e93 b = this.b.b();
        e93 b2 = wk9Var.b();
        if (b != null && b2 != null && b.i1() && b.Z1(j) != 0 && b2.Z1(j) != 0) {
            long Z1 = b.Z1(j);
            long P1 = b.P1();
            long c = b.c(P1);
            long j3 = Z1 + P1;
            long j4 = j3 - 1;
            long y = b.y(j4, j) + b.c(j4);
            long P12 = b2.P1();
            long c2 = b2.c(P12);
            int i = (y > c2 ? 1 : (y == c2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - P12) + j5;
            } else if (i >= 0) {
                if (c2 < c) {
                    A0 = j5 - (b2.A0(c, j) - P1);
                } else {
                    A0 = (b.A0(c2, j) - P12) + j5;
                }
                j2 = A0;
            } else {
                throw new IOException();
            }
            return new id3(j, wk9Var, this.c, this.a, j2, b2);
        }
        return new id3(j, wk9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        e93 e93Var = this.d;
        e93Var.getClass();
        long j2 = this.e;
        e93Var.getClass();
        return (e93Var.g2(j2, j) + (e93Var.F(j2, j) + this.f)) - 1;
    }

    public final long c() {
        e93 e93Var = this.d;
        e93Var.getClass();
        return e93Var.Z1(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        e93 e93Var = this.d;
        e93Var.getClass();
        return e93Var.y(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        e93 e93Var = this.d;
        e93Var.getClass();
        return e93Var.c(j - this.f);
    }

    public final boolean f(long j, long j2) {
        e93 e93Var = this.d;
        e93Var.getClass();
        if (!e93Var.i1() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
