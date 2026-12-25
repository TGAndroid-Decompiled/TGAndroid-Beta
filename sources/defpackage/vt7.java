package defpackage;

import android.util.Pair;
public final class vt7 implements nga {
    public final long[] a;
    public final long[] b;
    public final long c;

    public vt7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? swc.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        double d;
        int f = swc.f(jArr, j, true);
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
    public final long d(long j) {
        return swc.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final hga f(long j) {
        Pair i = i(swc.n0(swc.k(j, 0L, this.c)), this.b, this.a);
        kga kgaVar = new kga(swc.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new hga(kgaVar, kgaVar);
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
