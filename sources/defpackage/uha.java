package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class uha extends sha {
    public final xh8 j;
    public final xh8 k;
    public final long l;

    public uha(ik9 ik9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, xh8 xh8Var, xh8 xh8Var2, long j7, long j8) {
        super(ik9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = xh8Var;
        this.k = xh8Var2;
        this.l = j4;
    }

    @Override
    public final xha a() {
        return new uha(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final ik9 b(nt9 nt9Var) {
        xh8 xh8Var = this.j;
        if (xh8Var != null) {
            ix4 ix4Var = nt9Var.a;
            return new ik9(0L, -1L, xh8Var.u(ix4Var.k, 0L, 0L, ix4Var.a));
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
    public final ik9 i(lt9 lt9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((vha) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        ix4 ix4Var = lt9Var.a;
        String str = ix4Var.a;
        return new ik9(0L, -1L, this.k.u(ix4Var.k, j, j4, str));
    }
}
