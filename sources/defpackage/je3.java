package defpackage;

import java.math.BigInteger;
public final class je3 implements s5a {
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
    public final r5a e(long j) {
        ke3 ke3Var = this.a;
        long j2 = ke3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ke3Var.d.i * j) / 1000000);
        long j3 = ke3Var.c;
        u5a u5aVar = new u5a(j, wjc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ke3Var.f)).longValue() + j2) - 30000, ke3Var.b, j3 - 1));
        return new r5a(u5aVar, u5aVar);
    }

    @Override
    public final long h() {
        ke3 ke3Var = this.a;
        return (ke3Var.f * 1000000) / ke3Var.d.i;
    }
}
