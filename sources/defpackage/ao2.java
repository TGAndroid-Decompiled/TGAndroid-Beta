package defpackage;
public final class ao2 extends tx4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public ao2(lbc lbcVar, long j, long j2, boolean z) {
        super(lbcVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new bo2(j, 2, j2);
        }
        boolean z2 = false;
        if (lbcVar.h() == 1) {
            kbc m = lbcVar.m(0, new kbc(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new bo2(1);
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
        throw new bo2(0);
    }

    @Override
    public final ibc f(int i, ibc ibcVar, boolean z) {
        this.e.f(0, ibcVar, z);
        long j = ibcVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = ibcVar.a;
        Object obj2 = ibcVar.b;
        ha haVar = ha.c;
        ibcVar.h(obj, obj2, 0, j3, j, ibcVar.f);
        return ibcVar;
    }

    @Override
    public final kbc m(int i, kbc kbcVar, long j) {
        this.e.m(0, kbcVar, 0L);
        long j2 = kbcVar.o;
        long j3 = this.f;
        kbcVar.o = j2 + j3;
        kbcVar.l = this.h;
        kbcVar.h = this.i;
        long j4 = kbcVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            kbcVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            kbcVar.k = max - j3;
        }
        long n0 = swc.n0(j3);
        long j6 = kbcVar.d;
        if (j6 != -9223372036854775807L) {
            kbcVar.d = j6 + n0;
        }
        long j7 = kbcVar.e;
        if (j7 != -9223372036854775807L) {
            kbcVar.e = j7 + n0;
        }
        return kbcVar;
    }
}
