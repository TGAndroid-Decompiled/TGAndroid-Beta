package defpackage;
public final class kl2 extends fs4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public kl2(j0c j0cVar, long j, long j2, boolean z) {
        super(j0cVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new ll2(j, 2, j2);
        }
        boolean z2 = false;
        if (j0cVar.h() == 1) {
            i0c m = j0cVar.m(0, new i0c(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new ll2(1);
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
        throw new ll2(0);
    }

    @Override
    public final g0c f(int i, g0c g0cVar, boolean z) {
        this.e.f(0, g0cVar, z);
        long j = g0cVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = g0cVar.a;
        Object obj2 = g0cVar.b;
        ga gaVar = ga.c;
        g0cVar.h(obj, obj2, 0, j3, j, g0cVar.f);
        return g0cVar;
    }

    @Override
    public final i0c m(int i, i0c i0cVar, long j) {
        this.e.m(0, i0cVar, 0L);
        long j2 = i0cVar.o;
        long j3 = this.f;
        i0cVar.o = j2 + j3;
        i0cVar.l = this.h;
        i0cVar.h = this.i;
        long j4 = i0cVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            i0cVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            i0cVar.k = max - j3;
        }
        long i0 = nkc.i0(j3);
        long j6 = i0cVar.d;
        if (j6 != -9223372036854775807L) {
            i0cVar.d = j6 + i0;
        }
        long j7 = i0cVar.e;
        if (j7 != -9223372036854775807L) {
            i0cVar.e = j7 + i0;
        }
        return i0cVar;
    }
}
