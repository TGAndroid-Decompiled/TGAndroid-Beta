package defpackage;

import java.math.BigInteger;
public final class ef3 implements b9a {
    public final ff3 a;

    public ef3(ff3 ff3Var) {
        this.a = ff3Var;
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
    public final a9a f(long j) {
        ff3 ff3Var = this.a;
        long j2 = ff3Var.b;
        BigInteger valueOf = BigInteger.valueOf((ff3Var.d.i * j) / 1000000);
        long j3 = ff3Var.c;
        d9a d9aVar = new d9a(j, lbf.k((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(ff3Var.f)).longValue() + j2) - 30000, ff3Var.b, j3 - 1));
        return new a9a(d9aVar, d9aVar);
    }

    @Override
    public final long h() {
        ff3 ff3Var = this.a;
        return (ff3Var.f * 1000000) / ff3Var.d.i;
    }
}
