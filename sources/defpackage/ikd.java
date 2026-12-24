package defpackage;

import java.math.RoundingMode;
public final class ikd implements iha {
    public final sq2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public ikd(sq2 sq2Var, int i, long j, long j2) {
        this.a = sq2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / sq2Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final hha f(long j) {
        sq2 sq2Var = this.a;
        long j2 = (sq2Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long k = ayc.k(j2, 0L, j3);
        int i = sq2Var.c;
        long j4 = this.c;
        long i2 = i(k);
        kha khaVar = new kha(i2, (i * k) + j4);
        if (i2 < j && k != j3) {
            long j5 = k + 1;
            return new hha(khaVar, new kha(i(j5), (i * j5) + j4));
        }
        return new hha(khaVar, khaVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = ayc.a;
        return ayc.g0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
