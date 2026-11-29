package defpackage;
public final class tk2 extends aq4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public tk2(cvb cvbVar, long j, long j2, boolean z) {
        super(cvbVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new uk2(j, 2, j2);
        }
        boolean z2 = false;
        if (cvbVar.h() == 1) {
            bvb m = cvbVar.m(0, new bvb(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new uk2(1);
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
        throw new uk2(0);
    }

    @Override
    public final zub f(int i, zub zubVar, boolean z) {
        this.e.f(0, zubVar, z);
        long j = zubVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = zubVar.a;
        Object obj2 = zubVar.b;
        ea eaVar = ea.c;
        zubVar.h(obj, obj2, 0, j3, j, zubVar.f);
        return zubVar;
    }

    @Override
    public final bvb m(int i, bvb bvbVar, long j) {
        this.e.m(0, bvbVar, 0L);
        long j2 = bvbVar.o;
        long j3 = this.f;
        bvbVar.o = j2 + j3;
        bvbVar.l = this.h;
        bvbVar.h = this.i;
        long j4 = bvbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            bvbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            bvbVar.k = max - j3;
        }
        long i0 = ifc.i0(j3);
        long j6 = bvbVar.d;
        if (j6 != -9223372036854775807L) {
            bvbVar.d = j6 + i0;
        }
        long j7 = bvbVar.e;
        if (j7 != -9223372036854775807L) {
            bvbVar.e = j7 + i0;
        }
        return bvbVar;
    }
}
