package defpackage;

import java.io.IOException;
public final class tf3 {
    public final i61 a;
    public final gt9 b;
    public final pj0 c;
    public final gb3 d;
    public final long e;
    public final long f;

    public tf3(long j, gt9 gt9Var, pj0 pj0Var, i61 i61Var, long j2, gb3 gb3Var) {
        this.e = j;
        this.b = gt9Var;
        this.c = pj0Var;
        this.f = j2;
        this.a = i61Var;
        this.d = gb3Var;
    }

    public final tf3 a(long j, gt9 gt9Var) {
        long C0;
        long j2;
        gb3 b = this.b.b();
        gb3 b2 = gt9Var.b();
        if (b != null && b2 != null && b.t1() && b.Z1(j) != 0 && b2.Z1(j) != 0) {
            long Z1 = b.Z1(j);
            long R1 = b.R1();
            long f = b.f(R1);
            long j3 = Z1 + R1;
            long j4 = j3 - 1;
            long t = b.t(j4, j) + b.f(j4);
            long R12 = b2.R1();
            long f2 = b2.f(R12);
            int i = (t > f2 ? 1 : (t == f2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - R12) + j5;
            } else if (i >= 0) {
                if (f2 < f) {
                    C0 = j5 - (b2.C0(f, j) - R1);
                } else {
                    C0 = (b.C0(f2, j) - R12) + j5;
                }
                j2 = C0;
            } else {
                throw new IOException();
            }
            return new tf3(j, gt9Var, this.c, this.a, j2, b2);
        }
        return new tf3(j, gt9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        gb3 gb3Var = this.d;
        gb3Var.getClass();
        long j2 = this.e;
        gb3Var.getClass();
        return (gb3Var.b2(j2, j) + (gb3Var.y(j2, j) + this.f)) - 1;
    }

    public final long c() {
        gb3 gb3Var = this.d;
        gb3Var.getClass();
        return gb3Var.Z1(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        gb3 gb3Var = this.d;
        gb3Var.getClass();
        return gb3Var.t(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        gb3 gb3Var = this.d;
        gb3Var.getClass();
        return gb3Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        gb3 gb3Var = this.d;
        gb3Var.getClass();
        if (!gb3Var.t1() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
