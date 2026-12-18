package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class ega extends cga {
    public final e29 j;
    public final e29 k;
    public final long l;

    public ega(oi9 oi9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, e29 e29Var, e29 e29Var2, long j7, long j8) {
        super(oi9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = e29Var;
        this.k = e29Var2;
        this.l = j4;
    }

    @Override
    public final hga a() {
        return new ega(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final oi9 b(vr9 vr9Var) {
        e29 e29Var = this.j;
        if (e29Var != null) {
            ew4 ew4Var = vr9Var.a;
            return new oi9(0L, -1L, e29Var.A(ew4Var.k, 0L, 0L, ew4Var.a));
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
        int i = pj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final oi9 i(tr9 tr9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((fga) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        ew4 ew4Var = tr9Var.a;
        String str = ew4Var.a;
        return new oi9(0L, -1L, this.k.A(ew4Var.k, j, j4, str));
    }
}
