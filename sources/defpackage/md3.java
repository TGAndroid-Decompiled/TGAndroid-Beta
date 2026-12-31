package defpackage;

import java.math.BigInteger;
public final class md3 implements a3a {
    public final nd3 a;

    public md3(nd3 nd3Var) {
        this.a = nd3Var;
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
    public final z2a f(long j) {
        nd3 nd3Var = this.a;
        long j2 = nd3Var.b;
        BigInteger valueOf = BigInteger.valueOf((nd3Var.d.i * j) / 1000000);
        long j3 = nd3Var.c;
        c3a c3aVar = new c3a(j, pjf.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(nd3Var.f)).longValue() + j2) - 30000, nd3Var.b, j3 - 1));
        return new z2a(c3aVar, c3aVar);
    }

    @Override
    public final long h() {
        nd3 nd3Var = this.a;
        return (nd3Var.f * 1000000) / nd3Var.d.i;
    }
}
