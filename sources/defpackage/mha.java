package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class mha extends kha {
    public final sh8 j;
    public final sh8 k;
    public final long l;

    public mha(dk9 dk9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, sh8 sh8Var, sh8 sh8Var2, long j7, long j8) {
        super(dk9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = sh8Var;
        this.k = sh8Var2;
        this.l = j4;
    }

    @Override
    public final pha a() {
        return new mha(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final dk9 b(gt9 gt9Var) {
        sh8 sh8Var = this.j;
        if (sh8Var != null) {
            cx4 cx4Var = gt9Var.a;
            return new dk9(0L, -1L, sh8Var.t(cx4Var.k, 0L, 0L, cx4Var.a));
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
        int i = mk0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final dk9 i(et9 et9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((nha) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        cx4 cx4Var = et9Var.a;
        String str = cx4Var.a;
        return new dk9(0L, -1L, this.k.t(cx4Var.k, j, j4, str));
    }
}
