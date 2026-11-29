package defpackage;

import java.math.BigInteger;
public final class sd3 implements s1a {
    public final td3 a;

    public sd3(td3 td3Var) {
        this.a = td3Var;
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
    public final r1a e(long j) {
        td3 td3Var = this.a;
        long j2 = td3Var.b;
        BigInteger valueOf = BigInteger.valueOf((td3Var.d.i * j) / 1000000);
        long j3 = td3Var.c;
        u1a u1aVar = new u1a(j, ifc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(td3Var.f)).longValue() + j2) - 30000, td3Var.b, j3 - 1));
        return new r1a(u1aVar, u1aVar);
    }

    @Override
    public final long h() {
        td3 td3Var = this.a;
        return (td3Var.f * 1000000) / td3Var.d.i;
    }
}
