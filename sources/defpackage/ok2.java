package defpackage;
public final class ok2 extends xq4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public ok2(cxb cxbVar, long j, long j2, boolean z) {
        super(cxbVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new pk2(j, 2, j2);
        }
        boolean z2 = false;
        if (cxbVar.h() == 1) {
            bxb m = cxbVar.m(0, new bxb(), 0L);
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
    public final zwb f(int i, zwb zwbVar, boolean z) {
        this.e.f(0, zwbVar, z);
        long j = zwbVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = zwbVar.a;
        Object obj2 = zwbVar.b;
        da daVar = da.c;
        zwbVar.h(obj, obj2, 0, j3, j, zwbVar.f);
        return zwbVar;
    }

    @Override
    public final bxb m(int i, bxb bxbVar, long j) {
        this.e.m(0, bxbVar, 0L);
        long j2 = bxbVar.o;
        long j3 = this.f;
        bxbVar.o = j2 + j3;
        bxbVar.l = this.h;
        bxbVar.h = this.i;
        long j4 = bxbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            bxbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            bxbVar.k = max - j3;
        }
        long i0 = jhc.i0(j3);
        long j6 = bxbVar.d;
        if (j6 != -9223372036854775807L) {
            bxbVar.d = j6 + i0;
        }
        long j7 = bxbVar.e;
        if (j7 != -9223372036854775807L) {
            bxbVar.e = j7 + i0;
        }
        return bxbVar;
    }
}
