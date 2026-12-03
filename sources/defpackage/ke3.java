package defpackage;

import java.math.BigInteger;
public final class ke3 implements k4a {
    public final le3 a;

    public ke3(le3 le3Var) {
        this.a = le3Var;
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
    public final j4a e(long j) {
        le3 le3Var = this.a;
        long j2 = le3Var.b;
        BigInteger valueOf = BigInteger.valueOf((le3Var.d.i * j) / 1000000);
        long j3 = le3Var.c;
        m4a m4aVar = new m4a(j, hic.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(le3Var.f)).longValue() + j2) - 30000, le3Var.b, j3 - 1));
        return new j4a(m4aVar, m4aVar);
    }

    @Override
    public final long h() {
        le3 le3Var = this.a;
        return (le3Var.f * 1000000) / le3Var.d.i;
    }
}
