package defpackage;

import java.math.BigInteger;
public final class qd3 implements u3a {
    public final rd3 a;

    public qd3(rd3 rd3Var) {
        this.a = rd3Var;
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
    public final t3a e(long j) {
        rd3 rd3Var = this.a;
        long j2 = rd3Var.b;
        BigInteger valueOf = BigInteger.valueOf((rd3Var.d.i * j) / 1000000);
        long j3 = rd3Var.c;
        w3a w3aVar = new w3a(j, mhc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(rd3Var.f)).longValue() + j2) - 30000, rd3Var.b, j3 - 1));
        return new t3a(w3aVar, w3aVar);
    }

    @Override
    public final long h() {
        rd3 rd3Var = this.a;
        return (rd3Var.f * 1000000) / rd3Var.d.i;
    }
}
