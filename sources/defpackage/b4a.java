package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class b4a extends z3a {
    public final ds9 j;
    public final ds9 k;
    public final long l;

    public b4a(a79 a79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, ds9 ds9Var, ds9 ds9Var2, long j7, long j8) {
        super(a79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = ds9Var;
        this.k = ds9Var2;
        this.l = j4;
    }

    @Override
    public final e4a a() {
        return new b4a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final a79 b(mg9 mg9Var) {
        ds9 ds9Var = this.j;
        if (ds9Var != null) {
            jq4 jq4Var = mg9Var.a;
            return new a79(0L, -1L, ds9Var.f(jq4Var.k, 0L, 0L, jq4Var.a));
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
        int i = ei0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final a79 i(kg9 kg9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((c4a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        jq4 jq4Var = kg9Var.a;
        String str = jq4Var.a;
        return new a79(0L, -1L, this.k.f(jq4Var.k, j, j4, str));
    }
}
