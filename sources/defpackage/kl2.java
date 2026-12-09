package defpackage;
public final class kl2 extends hs4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public kl2(o0c o0cVar, long j, long j2, boolean z) {
        super(o0cVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new ll2(j, 2, j2);
        }
        boolean z2 = false;
        if (o0cVar.h() == 1) {
            n0c m = o0cVar.m(0, new n0c(), 0L);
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
    public final l0c f(int i, l0c l0cVar, boolean z) {
        this.e.f(0, l0cVar, z);
        long j = l0cVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = l0cVar.a;
        Object obj2 = l0cVar.b;
        ga gaVar = ga.c;
        l0cVar.h(obj, obj2, 0, j3, j, l0cVar.f);
        return l0cVar;
    }

    @Override
    public final n0c m(int i, n0c n0cVar, long j) {
        this.e.m(0, n0cVar, 0L);
        long j2 = n0cVar.o;
        long j3 = this.f;
        n0cVar.o = j2 + j3;
        n0cVar.l = this.h;
        n0cVar.h = this.i;
        long j4 = n0cVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            n0cVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            n0cVar.k = max - j3;
        }
        long i0 = wkc.i0(j3);
        long j6 = n0cVar.d;
        if (j6 != -9223372036854775807L) {
            n0cVar.d = j6 + i0;
        }
        long j7 = n0cVar.e;
        if (j7 != -9223372036854775807L) {
            n0cVar.e = j7 + i0;
        }
        return n0cVar;
    }
}
