package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class u4a extends s4a {
    public final xs9 j;
    public final xs9 k;
    public final long l;

    public u4a(w79 w79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, xs9 xs9Var, xs9 xs9Var2, long j7, long j8) {
        super(w79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = xs9Var;
        this.k = xs9Var2;
        this.l = j4;
    }

    @Override
    public final x4a a() {
        return new u4a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final w79 b(eh9 eh9Var) {
        xs9 xs9Var = this.j;
        if (xs9Var != null) {
            cr4 cr4Var = eh9Var.a;
            return new w79(0L, -1L, xs9Var.j(cr4Var.k, 0L, 0L, cr4Var.a));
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
    public final w79 i(ch9 ch9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((v4a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        cr4 cr4Var = ch9Var.a;
        String str = cr4Var.a;
        return new w79(0L, -1L, this.k.j(cr4Var.k, j, j4, str));
    }
}
