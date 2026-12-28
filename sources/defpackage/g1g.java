package defpackage;
public final class g1g implements l7a {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public g1g(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = rsh.a(j3 - i, j2);
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    @Override
    public final long a() {
        return this.f;
    }

    @Override
    public final long b(long j) {
        long j2;
        double d;
        long j3 = j - this.a;
        if (d() && j3 > this.b) {
            long[] jArr = this.g;
            jArr.getClass();
            double d2 = (j3 * 256.0d) / this.e;
            int f = t7f.f(jArr, (long) d2, true);
            long j4 = this.c;
            long j5 = (f * j4) / 100;
            long j6 = jArr[f];
            int i = f + 1;
            long j7 = (j4 * i) / 100;
            if (f == 99) {
                j2 = 256;
            } else {
                j2 = jArr[i];
            }
            if (j6 == j2) {
                d = 0.0d;
            } else {
                d = (d2 - j6) / (j2 - j6);
            }
            return Math.round(d * (j7 - j5)) + j5;
        }
        return 0L;
    }

    @Override
    public final long c() {
        return this.a + this.b;
    }

    @Override
    public final boolean d() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final e7a f(long j) {
        double d;
        double d2;
        boolean d3 = d();
        int i = this.b;
        long j2 = this.a;
        if (!d3) {
            h7a h7aVar = new h7a(0L, j2 + i);
            return new e7a(h7aVar, h7aVar);
        }
        long k = t7f.k(j, 0L, this.c);
        double d4 = (k * 100.0d) / this.c;
        double d5 = 0.0d;
        if (d4 <= 0.0d) {
            d = 256.0d;
        } else if (d4 >= 100.0d) {
            d = 256.0d;
            d5 = 256.0d;
        } else {
            int i2 = (int) d4;
            long[] jArr = this.g;
            jArr.getClass();
            double d6 = jArr[i2];
            if (i2 == 99) {
                d = 256.0d;
                d2 = 256.0d;
            } else {
                d = 256.0d;
                d2 = jArr[i2 + 1];
            }
            d5 = ((d2 - d6) * (d4 - i2)) + d6;
        }
        long j3 = this.e;
        h7a h7aVar2 = new h7a(k, j2 + t7f.k(Math.round((d5 / d) * j3), i, j3 - 1));
        return new e7a(h7aVar2, h7aVar2);
    }

    @Override
    public final int g() {
        return this.d;
    }

    @Override
    public final long h() {
        return this.c;
    }
}
