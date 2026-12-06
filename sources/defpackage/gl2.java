package defpackage;
public final class gl2 extends bs4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public gl2(uzb uzbVar, long j, long j2, boolean z) {
        super(uzbVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new hl2(j, 2, j2);
        }
        boolean z2 = false;
        if (uzbVar.h() == 1) {
            tzb m = uzbVar.m(0, new tzb(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new hl2(1);
            }
            if (i == 0) {
                max = m.l;
            } else {
                max = Math.max(0L, j2);
            }
            long j3 = m.l;
            int i2 = (j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1));
            if (i2 != 0) {
                max = max > j3 ? j3 : max;
                if (max2 > max) {
                    max2 = max;
                }
            }
            this.f = max2;
            this.g = max;
            int i3 = (max > (-9223372036854775807L) ? 1 : (max == (-9223372036854775807L) ? 0 : -1));
            this.h = i3 != 0 ? max - max2 : -9223372036854775807L;
            if (m.h && (i3 == 0 || (i2 != 0 && max == j3))) {
                z2 = true;
            }
            this.i = z2;
            return;
        }
        throw new hl2(0);
    }

    @Override
    public final rzb f(int i, rzb rzbVar, boolean z) {
        this.e.f(0, rzbVar, z);
        long j = rzbVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = rzbVar.a;
        Object obj2 = rzbVar.b;
        ga gaVar = ga.c;
        rzbVar.h(obj, obj2, 0, j3, j, rzbVar.f);
        return rzbVar;
    }

    @Override
    public final tzb m(int i, tzb tzbVar, long j) {
        this.e.m(0, tzbVar, 0L);
        long j2 = tzbVar.o;
        long j3 = this.f;
        tzbVar.o = j2 + j3;
        tzbVar.l = this.h;
        tzbVar.h = this.i;
        long j4 = tzbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            tzbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            tzbVar.k = max - j3;
        }
        long i0 = dkc.i0(j3);
        long j6 = tzbVar.d;
        if (j6 != -9223372036854775807L) {
            tzbVar.d = j6 + i0;
        }
        long j7 = tzbVar.e;
        if (j7 != -9223372036854775807L) {
            tzbVar.e = j7 + i0;
        }
        return tzbVar;
    }
}
