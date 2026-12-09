package defpackage;

import android.util.Pair;
public final class qm7 implements b7a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public qm7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? wkc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        double d;
        int f = wkc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        long j5 = jArr2[i];
        if (j4 == j2) {
            d = 0.0d;
        } else {
            d = (j - j2) / (j4 - j2);
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) (d * (j5 - j3))) + j3));
    }

    @Override
    public final long a() {
        return -1L;
    }

    @Override
    public final long b() {
        return 0L;
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final long e(long j) {
        return wkc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override
    public final v6a f(long j) {
        Pair i = i(wkc.i0(wkc.j(j, 0L, this.c)), this.b, this.a);
        y6a y6aVar = new y6a(wkc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new v6a(y6aVar, y6aVar);
    }

    @Override
    public final int g() {
        return -2147483647;
    }

    @Override
    public final long h() {
        return this.c;
    }
}
