package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class j8a extends h8a {
    public final cn9 j;
    public final cn9 k;
    public final long l;

    public j8a(qb9 qb9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, cn9 cn9Var, cn9 cn9Var2, long j7, long j8) {
        super(qb9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = cn9Var;
        this.k = cn9Var2;
        this.l = j4;
    }

    @Override
    public final m8a a() {
        return new j8a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final qb9 b(wk9 wk9Var) {
        cn9 cn9Var = this.j;
        if (cn9Var != null) {
            is4 is4Var = wk9Var.a;
            return new qb9(0L, -1L, cn9Var.j(is4Var.k, 0L, 0L, is4Var.a));
        }
        return this.a;
    }

    @Override
    public final long e(long j) {
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            return arrayList.size();
        }
        long j2 = this.l;
        if (j2 != -1) {
            return (j2 - this.d) + 1;
        }
        if (j == -9223372036854775807L) {
            return -1L;
        }
        BigInteger multiply = BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.b));
        BigInteger multiply2 = BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i = dj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final qb9 i(uk9 uk9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((k8a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        is4 is4Var = uk9Var.a;
        String str = is4Var.a;
        return new qb9(0L, -1L, this.k.j(is4Var.k, j, j4, str));
    }
}
