package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class uga extends sga {
    public final xg8 j;
    public final xg8 k;
    public final long l;

    public uga(ij9 ij9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, xg8 xg8Var, xg8 xg8Var2, long j7, long j8) {
        super(ij9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = xg8Var;
        this.k = xg8Var2;
        this.l = j4;
    }

    @Override
    public final xga a() {
        return new uga(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final ij9 b(ns9 ns9Var) {
        xg8 xg8Var = this.j;
        if (xg8Var != null) {
            gx4 gx4Var = ns9Var.a;
            return new ij9(0L, -1L, xg8Var.u(gx4Var.k, 0L, 0L, gx4Var.a));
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
        int i = pk0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final ij9 i(ls9 ls9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((vga) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        gx4 gx4Var = ls9Var.a;
        String str = gx4Var.a;
        return new ij9(0L, -1L, this.k.u(gx4Var.k, j, j4, str));
    }
}
