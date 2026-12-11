package defpackage;

import java.math.BigInteger;
public final class se3 implements q6a {
    public final te3 a;

    public se3(te3 te3Var) {
        this.a = te3Var;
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
    public final p6a f(long j) {
        te3 te3Var = this.a;
        long j2 = te3Var.b;
        BigInteger valueOf = BigInteger.valueOf((te3Var.d.i * j) / 1000000);
        long j3 = te3Var.c;
        s6a s6aVar = new s6a(j, nkc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(te3Var.f)).longValue() + j2) - 30000, te3Var.b, j3 - 1));
        return new p6a(s6aVar, s6aVar);
    }

    @Override
    public final long h() {
        te3 te3Var = this.a;
        return (te3Var.f * 1000000) / te3Var.d.i;
    }
}
