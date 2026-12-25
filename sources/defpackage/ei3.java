package defpackage;

import java.math.BigInteger;
public final class ei3 implements iga {
    public final fi3 a;

    public ei3(fi3 fi3Var) {
        this.a = fi3Var;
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
    public final hga f(long j) {
        fi3 fi3Var = this.a;
        long j2 = fi3Var.b;
        BigInteger valueOf = BigInteger.valueOf((fi3Var.d.i * j) / 1000000);
        long j3 = fi3Var.c;
        kga kgaVar = new kga(j, swc.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(fi3Var.f)).longValue() + j2) - 30000, fi3Var.b, j3 - 1));
        return new hga(kgaVar, kgaVar);
    }

    @Override
    public final long h() {
        fi3 fi3Var = this.a;
        return (fi3Var.f * 1000000) / fi3Var.d.i;
    }
}
