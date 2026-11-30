package defpackage;

import java.math.RoundingMode;
public final class ezc implements k1a {
    public final qq9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ezc(qq9 qq9Var, int i, long j, long j2) {
        this.a = qq9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / qq9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final j1a e(long j) {
        qq9 qq9Var = this.a;
        long j2 = (qq9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = xec.j(j2, 0L, j3);
        int i = qq9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        m1a m1aVar = new m1a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new j1a(m1aVar, new m1a(i(j6), (i * j6) + j5));
        }
        return new j1a(m1aVar, m1aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = xec.a;
        return xec.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
