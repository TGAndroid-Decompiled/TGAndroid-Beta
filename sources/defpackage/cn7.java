package defpackage;

import android.util.Pair;
public final class cn7 implements l7a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public cn7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? t7f.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        double d;
        int f = t7f.f(jArr, j, true);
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
    public final long b(long j) {
        return t7f.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override
    public final long c() {
        return 0L;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final e7a f(long j) {
        Pair i = i(t7f.n0(t7f.k(j, 0L, this.c)), this.b, this.a);
        h7a h7aVar = new h7a(t7f.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new e7a(h7aVar, h7aVar);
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
