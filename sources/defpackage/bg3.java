package defpackage;

import java.io.IOException;
public final class bg3 {
    public final o61 a;
    public final nt9 b;
    public final sj0 c;
    public final ob3 d;
    public final long e;
    public final long f;

    public bg3(long j, nt9 nt9Var, sj0 sj0Var, o61 o61Var, long j2, ob3 ob3Var) {
        this.e = j;
        this.b = nt9Var;
        this.c = sj0Var;
        this.f = j2;
        this.a = o61Var;
        this.d = ob3Var;
    }

    public final bg3 a(long j, nt9 nt9Var) {
        long B0;
        long j2;
        ob3 b = this.b.b();
        ob3 b2 = nt9Var.b();
        if (b != null && b2 != null && b.w1() && b.W1(j) != 0 && b2.W1(j) != 0) {
            long W1 = b.W1(j);
            long O1 = b.O1();
            long d = b.d(O1);
            long j3 = W1 + O1;
            long j4 = j3 - 1;
            long l = b.l(j4, j) + b.d(j4);
            long O12 = b2.O1();
            long d2 = b2.d(O12);
            int i = (l > d2 ? 1 : (l == d2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - O12) + j5;
            } else if (i >= 0) {
                if (d2 < d) {
                    B0 = j5 - (b2.B0(d, j) - O1);
                } else {
                    B0 = (b.B0(d2, j) - O12) + j5;
                }
                j2 = B0;
            } else {
                throw new IOException();
            }
            return new bg3(j, nt9Var, this.c, this.a, j2, b2);
        }
        return new bg3(j, nt9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        long j2 = this.e;
        ob3Var.getClass();
        return (ob3Var.Y1(j2, j) + (ob3Var.u(j2, j) + this.f)) - 1;
    }

    public final long c() {
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        return ob3Var.W1(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        return ob3Var.l(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        return ob3Var.d(j - this.f);
    }

    public final boolean f(long j, long j2) {
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        if (!ob3Var.w1() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
