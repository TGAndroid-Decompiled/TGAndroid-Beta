package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class m3a extends k3a {
    public final c27 j;
    public final c27 k;
    public final long l;

    public m3a(n79 n79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, c27 c27Var, c27 c27Var2, long j7, long j8) {
        super(n79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = c27Var;
        this.k = c27Var2;
        this.l = j4;
    }

    @Override
    public final p3a a() {
        return new m3a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final n79 b(ig9 ig9Var) {
        c27 c27Var = this.j;
        if (c27Var != null) {
            qq4 qq4Var = ig9Var.a;
            return new n79(0L, -1L, c27Var.x(qq4Var.k, 0L, 0L, qq4Var.a));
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
        int i = nj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final n79 i(gg9 gg9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((n3a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        qq4 qq4Var = gg9Var.a;
        String str = qq4Var.a;
        return new n79(0L, -1L, this.k.x(qq4Var.k, j, j4, str));
    }
}
