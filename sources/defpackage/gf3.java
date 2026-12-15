package defpackage;

import java.math.BigInteger;
public final class gf3 implements x7a {
    public final hf3 a;

    public gf3(hf3 hf3Var) {
        this.a = hf3Var;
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
    public final w7a f(long j) {
        hf3 hf3Var = this.a;
        long j2 = hf3Var.b;
        BigInteger valueOf = BigInteger.valueOf((hf3Var.d.i * j) / 1000000);
        long j3 = hf3Var.c;
        z7a z7aVar = new z7a(j, nmc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(hf3Var.f)).longValue() + j2) - 30000, hf3Var.b, j3 - 1));
        return new w7a(z7aVar, z7aVar);
    }

    @Override
    public final long h() {
        hf3 hf3Var = this.a;
        return (hf3Var.f * 1000000) / hf3Var.d.i;
    }
}
