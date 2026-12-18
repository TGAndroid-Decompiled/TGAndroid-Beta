package defpackage;

import java.math.RoundingMode;
public final class uhd implements sfa {
    public final qp2 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public uhd(qp2 qp2Var, int i, long j, long j2) {
        this.a = qp2Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / qp2Var.c;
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
    public final rfa f(long j) {
        qp2 qp2Var = this.a;
        long j2 = (qp2Var.b * j) / (this.b * 1000000);
        long j3 = this.d - 1;
        long k = ovc.k(j2, 0L, j3);
        int i = qp2Var.c;
        long j4 = this.c;
        long i2 = i(k);
        ufa ufaVar = new ufa(i2, (i * k) + j4);
        if (i2 < j && k != j3) {
            long j5 = k + 1;
            return new rfa(ufaVar, new ufa(i(j5), (i * j5) + j4));
        }
        return new rfa(ufaVar, ufaVar);
    }

    @Override
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = this.a.b;
        String str = ovc.a;
        return ovc.g0(j * this.b, 1000000L, j2, RoundingMode.DOWN);
    }
}
