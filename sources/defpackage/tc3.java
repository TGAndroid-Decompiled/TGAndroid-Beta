package defpackage;

import java.math.BigInteger;
public final class tc3 implements k1a {
    public final uc3 a;

    public tc3(uc3 uc3Var) {
        this.a = uc3Var;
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
        uc3 uc3Var = this.a;
        long j2 = uc3Var.b;
        BigInteger valueOf = BigInteger.valueOf((uc3Var.d.i * j) / 1000000);
        long j3 = uc3Var.c;
        m1a m1aVar = new m1a(j, xec.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(uc3Var.f)).longValue() + j2) - 30000, uc3Var.b, j3 - 1));
        return new j1a(m1aVar, m1aVar);
    }

    @Override
    public final long h() {
        uc3 uc3Var = this.a;
        return (uc3Var.f * 1000000) / uc3Var.d.i;
    }
}
