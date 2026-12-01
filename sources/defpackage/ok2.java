package defpackage;
public final class ok2 extends wq4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public ok2(exb exbVar, long j, long j2, boolean z) {
        super(exbVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new pk2(j, 2, j2);
        }
        boolean z2 = false;
        if (exbVar.h() == 1) {
            dxb m = exbVar.m(0, new dxb(), 0L);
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
    public final bxb f(int i, bxb bxbVar, boolean z) {
        this.e.f(0, bxbVar, z);
        long j = bxbVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = bxbVar.a;
        Object obj2 = bxbVar.b;
        da daVar = da.c;
        bxbVar.h(obj, obj2, 0, j3, j, bxbVar.f);
        return bxbVar;
    }

    @Override
    public final dxb m(int i, dxb dxbVar, long j) {
        this.e.m(0, dxbVar, 0L);
        long j2 = dxbVar.o;
        long j3 = this.f;
        dxbVar.o = j2 + j3;
        dxbVar.l = this.h;
        dxbVar.h = this.i;
        long j4 = dxbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            dxbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            dxbVar.k = max - j3;
        }
        long i0 = mhc.i0(j3);
        long j6 = dxbVar.d;
        if (j6 != -9223372036854775807L) {
            dxbVar.d = j6 + i0;
        }
        long j7 = dxbVar.e;
        if (j7 != -9223372036854775807L) {
            dxbVar.e = j7 + i0;
        }
        return dxbVar;
    }
}
