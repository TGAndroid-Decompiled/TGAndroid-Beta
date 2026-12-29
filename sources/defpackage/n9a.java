package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class n9a extends l9a {
    public final cc7 j;
    public final cc7 k;
    public final long l;

    public n9a(vc9 vc9Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, cc7 cc7Var, cc7 cc7Var2, long j7, long j8) {
        super(vc9Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = cc7Var;
        this.k = cc7Var2;
        this.l = j4;
    }

    @Override
    public final q9a a() {
        return new n9a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final vc9 b(tl9 tl9Var) {
        cc7 cc7Var = this.j;
        if (cc7Var != null) {
            et4 et4Var = tl9Var.a;
            return new vc9(0L, -1L, cc7Var.s(et4Var.k, 0L, 0L, et4Var.a));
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
        int i = tj0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final vc9 i(rl9 rl9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((o9a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        et4 et4Var = rl9Var.a;
        String str = et4Var.a;
        return new vc9(0L, -1L, this.k.s(et4Var.k, j, j4, str));
    }
}
