package defpackage;

import java.math.RoundingMode;
public final class p3f implements aha {
    public final kq2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public p3f(kq2 kq2Var, int i, long j, long j2) {
        this.a = kq2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / kq2Var.c;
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
    public final zga e(long j) {
        kq2 kq2Var = this.a;
        long j2 = (kq2Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long k = ghe.k(j2, 0L, j3);
        int i = kq2Var.c;
        long j4 = this.c;
        long i2 = i(k);
        cha chaVar = new cha(i2, (i * k) + j4);
        if (i2 < j && k != j3) {
            long j5 = k + 1;
            return new zga(chaVar, new cha(i(j5), (i * j5) + j4));
        }
        return new zga(chaVar, chaVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = ghe.a;
        return ghe.g0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
