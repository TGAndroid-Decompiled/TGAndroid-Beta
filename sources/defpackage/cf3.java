package defpackage;

import java.math.BigInteger;
public final class cf3 implements v9a {
    public final df3 a;

    public cf3(df3 df3Var) {
        this.a = df3Var;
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
    public final u9a f(long j) {
        df3 df3Var = this.a;
        long j2 = df3Var.b;
        BigInteger valueOf = BigInteger.valueOf((df3Var.d.i * j) / 1000000);
        long j3 = df3Var.c;
        x9a x9aVar = new x9a(j, spc.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(df3Var.f)).longValue() + j2) - 30000, df3Var.b, j3 - 1));
        return new u9a(x9aVar, x9aVar);
    }

    @Override
    public final long h() {
        df3 df3Var = this.a;
        return (df3Var.f * 1000000) / df3Var.d.i;
    }
}
