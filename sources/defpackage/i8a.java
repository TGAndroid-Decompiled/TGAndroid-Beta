package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class i8a extends g8a {
    public final bn9 j;
    public final bn9 k;
    public final long l;

    public i8a(pb9 pb9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, bn9 bn9Var, bn9 bn9Var2, long j7, long j8) {
        super(pb9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = bn9Var;
        this.k = bn9Var2;
        this.l = j4;
    }

    @Override
    public final l8a a() {
        return new i8a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final pb9 b(vk9 vk9Var) {
        bn9 bn9Var = this.j;
        if (bn9Var != null) {
            hs4 hs4Var = vk9Var.a;
            return new pb9(0L, -1L, bn9Var.j(hs4Var.k, 0L, 0L, hs4Var.a));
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
    public final pb9 i(tk9 tk9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((j8a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        hs4 hs4Var = tk9Var.a;
        String str = hs4Var.a;
        return new pb9(0L, -1L, this.k.j(hs4Var.k, j, j4, str));
    }
}
