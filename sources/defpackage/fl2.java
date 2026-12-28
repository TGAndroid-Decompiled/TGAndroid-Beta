package defpackage;
public final class fl2 extends qt4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public fl2(cne cneVar, long j, long j2, boolean z) {
        super(cneVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new gl2(j, 2, j2);
        }
        boolean z2 = false;
        if (cneVar.h() == 1) {
            bne m = cneVar.m(0, new bne(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new gl2(1);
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
        throw new gl2(0);
    }

    @Override
    public final zme f(int i, zme zmeVar, boolean z) {
        this.e.f(0, zmeVar, z);
        long j = zmeVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = zmeVar.a;
        Object obj2 = zmeVar.b;
        fa faVar = fa.c;
        zmeVar.h(obj, obj2, 0, j3, j, zmeVar.f);
        return zmeVar;
    }

    @Override
    public final bne m(int i, bne bneVar, long j) {
        this.e.m(0, bneVar, 0L);
        long j2 = bneVar.o;
        long j3 = this.f;
        bneVar.o = j2 + j3;
        bneVar.l = this.h;
        bneVar.h = this.i;
        long j4 = bneVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            bneVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            bneVar.k = max - j3;
        }
        long n0 = t7f.n0(j3);
        long j6 = bneVar.d;
        if (j6 != -9223372036854775807L) {
            bneVar.d = j6 + n0;
        }
        long j7 = bneVar.e;
        if (j7 != -9223372036854775807L) {
            bneVar.e = j7 + n0;
        }
        return bneVar;
    }
}
