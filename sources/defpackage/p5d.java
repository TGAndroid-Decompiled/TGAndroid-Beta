package defpackage;

import java.math.RoundingMode;
public final class p5d implements w6a {
    public final ew9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public p5d(ew9 ew9Var, int i, long j, long j2) {
        this.a = ew9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ew9Var.c;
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
    public final v6a f(long j) {
        ew9 ew9Var = this.a;
        long j2 = (ew9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = wkc.j(j2, 0L, j3);
        int i = ew9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        y6a y6aVar = new y6a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new v6a(y6aVar, new y6a(i(j6), (i * j6) + j5));
        }
        return new v6a(y6aVar, y6aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = wkc.a;
        return wkc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
