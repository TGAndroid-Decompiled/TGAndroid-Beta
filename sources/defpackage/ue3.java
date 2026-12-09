package defpackage;

import java.math.BigInteger;
public final class ue3 implements w6a {
    public final ve3 a;

    public ue3(ve3 ve3Var) {
        this.a = ve3Var;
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
    public final v6a f(long j) {
        ve3 ve3Var = this.a;
        long j2 = ve3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ve3Var.d.i * j) / 1000000);
        long j3 = ve3Var.c;
        y6a y6aVar = new y6a(j, wkc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ve3Var.f)).longValue() + j2) - 30000, ve3Var.b, j3 - 1));
        return new v6a(y6aVar, y6aVar);
    }

    @Override
    public final long h() {
        ve3 ve3Var = this.a;
        return (ve3Var.f * 1000000) / ve3Var.d.i;
    }
}
