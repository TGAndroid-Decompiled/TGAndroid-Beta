package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class b7a extends z6a {
    public final op9 j;
    public final op9 k;
    public final long l;

    public b7a(la9 la9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, op9 op9Var, op9 op9Var2, long j7, long j8) {
        super(la9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = op9Var;
        this.k = op9Var2;
        this.l = j4;
    }

    @Override
    public final e7a a() {
        return new b7a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final la9 b(rj9 rj9Var) {
        op9 op9Var = this.j;
        if (op9Var != null) {
            sr4 sr4Var = rj9Var.a;
            return new la9(0L, -1L, op9Var.f(sr4Var.k, 0L, 0L, sr4Var.a));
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
    public final la9 i(pj9 pj9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((c7a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        sr4 sr4Var = pj9Var.a;
        String str = sr4Var.a;
        return new la9(0L, -1L, this.k.f(sr4Var.k, j, j4, str));
    }
}
