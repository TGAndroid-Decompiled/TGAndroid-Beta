package defpackage;

import java.math.BigInteger;
public final class df3 implements f7a {
    public final ef3 a;

    public df3(ef3 ef3Var) {
        this.a = ef3Var;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final e7a f(long j) {
        ef3 ef3Var = this.a;
        long j2 = ef3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ef3Var.d.i * j) / 1000000);
        long j3 = ef3Var.c;
        h7a h7aVar = new h7a(j, t7f.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ef3Var.f)).longValue() + j2) - 30000, ef3Var.b, j3 - 1));
        return new e7a(h7aVar, h7aVar);
    }

    @Override
    public final long h() {
        ef3 ef3Var = this.a;
        return (ef3Var.f * 1000000) / ef3Var.d.i;
    }
}
