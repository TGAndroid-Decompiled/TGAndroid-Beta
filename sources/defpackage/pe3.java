package defpackage;

import java.math.BigInteger;
public final class pe3 implements c6a {
    public final qe3 a;

    public pe3(qe3 qe3Var) {
        this.a = qe3Var;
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
        qe3 qe3Var = this.a;
        long j2 = qe3Var.b;
        BigInteger valueOf = BigInteger.valueOf((qe3Var.d.i * j) / 1000000);
        long j3 = qe3Var.c;
        e6a e6aVar = new e6a(j, dkc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(qe3Var.f)).longValue() + j2) - 30000, qe3Var.b, j3 - 1));
        return new b6a(e6aVar, e6aVar);
    }

    @Override
    public final long h() {
        qe3 qe3Var = this.a;
        return (qe3Var.f * 1000000) / qe3Var.d.i;
    }
}
