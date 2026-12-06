package defpackage;
public class jv2 implements c6a {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;
    public final boolean h;

    public jv2(long j, long j2, int i, int i2, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        this.h = z2;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
            return;
        }
        long j3 = j - j2;
        this.d = j3;
        this.f = ((Math.max(0L, j3) << 3) * 1000000) / i;
    }

    @Override
    public final boolean c() {
        if (this.d == -1 && !this.g) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        return this.h;
    }

    @Override
    public b6a f(long j) {
        long j2 = this.d;
        int i = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
        long j3 = this.b;
        if (i == 0 && !this.g) {
            e6a e6aVar = new e6a(0L, j3);
            return new b6a(e6aVar, e6aVar);
        }
        int i2 = this.e;
        long j4 = this.c;
        long j5 = (((i2 * j) / 8000000) / j4) * j4;
        if (i != 0) {
            j5 = Math.min(j5, j2 - j4);
        }
        long max = Math.max(j5, 0L) + j3;
        long max2 = ((Math.max(0L, max - j3) << 3) * 1000000) / i2;
        e6a e6aVar2 = new e6a(max2, max);
        if (i != 0 && max2 < j) {
            long j6 = max + j4;
            if (j6 < this.a) {
                return new b6a(e6aVar2, new e6a(((Math.max(0L, j6 - j3) << 3) * 1000000) / i2, j6));
            }
        }
        return new b6a(e6aVar2, e6aVar2);
    }

    @Override
    public long h() {
        return this.f;
    }
}
