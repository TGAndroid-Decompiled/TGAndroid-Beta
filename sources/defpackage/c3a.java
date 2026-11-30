package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class c3a extends a3a {
    public final er9 j;
    public final er9 k;
    public final long l;

    public c3a(b69 b69Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, er9 er9Var, er9 er9Var2, long j7, long j8) {
        super(b69Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = er9Var;
        this.k = er9Var2;
        this.l = j4;
    }

    @Override
    public final f3a a() {
        return new c3a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final b69 b(lf9 lf9Var) {
        er9 er9Var = this.j;
        if (er9Var != null) {
            np4 np4Var = lf9Var.a;
            return new b69(0L, -1L, er9Var.g(np4Var.k, 0L, 0L, np4Var.a));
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
        int i = uh0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final b69 i(jf9 jf9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((d3a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        np4 np4Var = jf9Var.a;
        String str = np4Var.a;
        return new b69(0L, -1L, this.k.g(np4Var.k, j, j4, str));
    }
}
