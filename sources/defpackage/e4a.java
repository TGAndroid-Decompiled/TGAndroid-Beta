package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
public final class e4a extends c4a {
    public final gs9 j;
    public final gs9 k;
    public final long l;

    public e4a(d79 d79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, gs9 gs9Var, gs9 gs9Var2, long j7, long j8) {
        super(d79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = gs9Var;
        this.k = gs9Var2;
        this.l = j4;
    }

    @Override
    public final h4a a() {
        return new e4a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override
    public final d79 b(pg9 pg9Var) {
        gs9 gs9Var = this.j;
        if (gs9Var != null) {
            kq4 kq4Var = pg9Var.a;
            return new d79(0L, -1L, gs9Var.f(kq4Var.k, 0L, 0L, kq4Var.a));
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
        int i = ei0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override
    public final d79 i(ng9 ng9Var, long j) {
        long j2;
        ArrayList arrayList = this.f;
        long j3 = j - this.d;
        if (arrayList != null) {
            j2 = ((f4a) arrayList.get((int) j3)).a;
        } else {
            j2 = j3 * this.e;
        }
        long j4 = j2;
        kq4 kq4Var = ng9Var.a;
        String str = kq4Var.a;
        return new d79(0L, -1L, this.k.f(kq4Var.k, j, j4, str));
    }
}
