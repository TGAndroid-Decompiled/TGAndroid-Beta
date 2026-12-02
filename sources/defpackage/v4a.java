package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class v4a extends t4a {
    public final ys9 j;
    public final ys9 k;
    public final long l;

    public v4a(x79 x79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, ys9 ys9Var, ys9 ys9Var2, long j7, long j8) {
        super(x79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = ys9Var;
        this.k = ys9Var2;
        this.l = j4;
    }

    @Override
    public final y4a a() {
        return new v4a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final x79 b(fh9 fh9Var) {
        ys9 ys9Var = this.j;
        if (ys9Var != null) {
            dr4 dr4Var = fh9Var.a;
            return new x79(0L, -1L, ys9Var.j(dr4Var.k, 0L, 0L, dr4Var.a));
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
        int i = ri0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final x79 i(dh9 dh9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((w4a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        dr4 dr4Var = dh9Var.a;
        String str = dr4Var.a;
        return new x79(0L, -1L, this.k.j(dr4Var.k, j, j4, str));
    }
}
