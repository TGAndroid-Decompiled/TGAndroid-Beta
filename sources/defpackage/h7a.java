package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class h7a extends f7a {
    public final kv9 j;
    public final kv9 k;
    public final long l;

    public h7a(ua9 ua9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, kv9 kv9Var, kv9 kv9Var2, long j7, long j8) {
        super(ua9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = kv9Var;
        this.k = kv9Var2;
        this.l = j4;
    }

    @Override
    public final k7a a() {
        return new h7a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final ua9 b(ak9 ak9Var) {
        kv9 kv9Var = this.j;
        if (kv9Var != null) {
            ur4 ur4Var = ak9Var.a;
            return new ua9(0L, -1L, kv9Var.f(ur4Var.k, 0L, 0L, ur4Var.a));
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
        int i = cj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final ua9 i(yj9 yj9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((i7a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        ur4 ur4Var = yj9Var.a;
        String str = ur4Var.a;
        return new ua9(0L, -1L, this.k.f(ur4Var.k, j, j4, str));
    }
}
