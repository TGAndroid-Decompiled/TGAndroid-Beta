package defpackage;

import java.math.BigInteger;
public final class ch3 implements sfa {
    public final dh3 a;

    public ch3(dh3 dh3Var) {
        this.a = dh3Var;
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
        dh3 dh3Var = this.a;
        long j2 = dh3Var.b;
        BigInteger valueOf = BigInteger.valueOf((dh3Var.d.i * j) / 1000000);
        long j3 = dh3Var.c;
        ufa ufaVar = new ufa(j, ovc.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(dh3Var.f)).longValue() + j2) - 30000, dh3Var.b, j3 - 1));
        return new rfa(ufaVar, ufaVar);
    }

    @Override
    public final long h() {
        dh3 dh3Var = this.a;
        return (dh3Var.f * 1000000) / dh3Var.d.i;
    }
}
