package defpackage;

import java.math.RoundingMode;
public final class v0d implements r2a {
    public final yr9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public v0d(yr9 yr9Var, int i, long j, long j2) {
        this.a = yr9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / yr9Var.c;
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
    public final q2a e(long j) {
        yr9 yr9Var = this.a;
        long j2 = (yr9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = egc.j(j2, 0L, j3);
        int i = yr9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        t2a t2aVar = new t2a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new q2a(t2aVar, new t2a(i(j6), (i * j6) + j5));
        }
        return new q2a(t2aVar, t2aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = egc.a;
        return egc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
