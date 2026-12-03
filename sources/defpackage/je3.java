package defpackage;

import java.math.BigInteger;
public final class je3 implements j4a {
    public final ke3 a;

    public je3(ke3 ke3Var) {
        this.a = ke3Var;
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
    public final i4a e(long j) {
        ke3 ke3Var = this.a;
        long j2 = ke3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ke3Var.d.i * j) / 1000000);
        long j3 = ke3Var.c;
        l4a l4aVar = new l4a(j, gic.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ke3Var.f)).longValue() + j2) - 30000, ke3Var.b, j3 - 1));
        return new i4a(l4aVar, l4aVar);
    }

    @Override
    public final long h() {
        ke3 ke3Var = this.a;
        return (ke3Var.f * 1000000) / ke3Var.d.i;
    }
}
