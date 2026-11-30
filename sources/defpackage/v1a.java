package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class v1a extends t1a {
    public final uq9 j;
    public final uq9 k;
    public final long l;

    public v1a(v49 v49Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, uq9 uq9Var, uq9 uq9Var2, long j7, long j8) {
        super(v49Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = uq9Var;
        this.k = uq9Var2;
        this.l = j4;
    }

    @Override
    public final y1a a() {
        return new v1a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final v49 b(ee9 ee9Var) {
        uq9 uq9Var = this.j;
        if (uq9Var != null) {
            ip4 ip4Var = ee9Var.a;
            return new v49(0L, -1L, uq9Var.g(ip4Var.k, 0L, 0L, ip4Var.a));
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
    public final v49 i(ce9 ce9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((w1a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        ip4 ip4Var = ce9Var.a;
        String str = ip4Var.a;
        return new v49(0L, -1L, this.k.g(ip4Var.k, j, j4, str));
    }
}
