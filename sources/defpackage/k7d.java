package defpackage;

import java.math.RoundingMode;
public final class k7d implements y7a {
    public final fx9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public k7d(fx9 fx9Var, int i, long j, long j2) {
        this.a = fx9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / fx9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final x7a f(long j) {
        fx9 fx9Var = this.a;
        long j2 = (fx9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = pmc.j(j2, 0L, j3);
        int i = fx9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        a8a a8aVar = new a8a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new x7a(a8aVar, new a8a(i(j6), (i * j6) + j5));
        }
        return new x7a(a8aVar, a8aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = pmc.a;
        return pmc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
