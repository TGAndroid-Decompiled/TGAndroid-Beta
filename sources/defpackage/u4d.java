package defpackage;

import java.math.RoundingMode;
public final class u4d implements c6a {
    public final iv9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public u4d(iv9 iv9Var, int i, long j, long j2) {
        this.a = iv9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / iv9Var.c;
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
    public final b6a f(long j) {
        iv9 iv9Var = this.a;
        long j2 = (iv9Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long j4 = dkc.j(j2, 0L, j3);
        int i = iv9Var.c;
        long j5 = this.c;
        long i2 = i(j4);
        e6a e6aVar = new e6a(i2, (i * j4) + j5);
        if (i2 < j && j4 != j3) {
            long j6 = j4 + 1;
            return new b6a(e6aVar, new e6a(i(j6), (i * j6) + j5));
        }
        return new b6a(e6aVar, e6aVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = dkc.a;
        return dkc.b0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
