package defpackage;
public final class ok2 extends wq4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public ok2(zwb zwbVar, long j, long j2, boolean z) {
        super(zwbVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new pk2(j, 2, j2);
        }
        boolean z2 = false;
        if (zwbVar.h() == 1) {
            ywb m = zwbVar.m(0, new ywb(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new pk2(1);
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
        throw new pk2(0);
    }

    @Override
    public final wwb f(int i, wwb wwbVar, boolean z) {
        this.e.f(0, wwbVar, z);
        long j = wwbVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = wwbVar.a;
        Object obj2 = wwbVar.b;
        da daVar = da.c;
        wwbVar.h(obj, obj2, 0, j3, j, wwbVar.f);
        return wwbVar;
    }

    @Override
    public final ywb m(int i, ywb ywbVar, long j) {
        this.e.m(0, ywbVar, 0L);
        long j2 = ywbVar.o;
        long j3 = this.f;
        ywbVar.o = j2 + j3;
        ywbVar.l = this.h;
        ywbVar.h = this.i;
        long j4 = ywbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            ywbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            ywbVar.k = max - j3;
        }
        long i0 = ghc.i0(j3);
        long j6 = ywbVar.d;
        if (j6 != -9223372036854775807L) {
            ywbVar.d = j6 + i0;
        }
        long j7 = ywbVar.e;
        if (j7 != -9223372036854775807L) {
            ywbVar.e = j7 + i0;
        }
        return ywbVar;
    }
}
