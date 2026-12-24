package defpackage;

import java.math.BigInteger;
public final class gi3 implements iha {
    public final hi3 a;

    public gi3(hi3 hi3Var) {
        this.a = hi3Var;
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
        hi3 hi3Var = this.a;
        long j2 = hi3Var.b;
        BigInteger valueOf = BigInteger.valueOf((hi3Var.d.i * j) / 1000000);
        long j3 = hi3Var.c;
        kha khaVar = new kha(j, ayc.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(hi3Var.f)).longValue() + j2) - 30000, hi3Var.b, j3 - 1));
        return new hha(khaVar, khaVar);
    }

    @Override
    public final long h() {
        hi3 hi3Var = this.a;
        return (hi3Var.f * 1000000) / hi3Var.d.i;
    }
}
