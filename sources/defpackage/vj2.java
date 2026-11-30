package defpackage;
public final class vj2 extends aq4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public vj2(xvb xvbVar, long j, long j2, boolean z) {
        super(xvbVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new wj2(j, 2, j2);
        }
        boolean z2 = false;
        if (xvbVar.h() == 1) {
            wvb m = xvbVar.m(0, new wvb(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new wj2(1);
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
        throw new wj2(0);
    }

    @Override
    public final uvb f(int i, uvb uvbVar, boolean z) {
        this.e.f(0, uvbVar, z);
        long j = uvbVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = uvbVar.a;
        Object obj2 = uvbVar.b;
        ea eaVar = ea.c;
        uvbVar.h(obj, obj2, 0, j3, j, uvbVar.f);
        return uvbVar;
    }

    @Override
    public final wvb m(int i, wvb wvbVar, long j) {
        this.e.m(0, wvbVar, 0L);
        long j2 = wvbVar.o;
        long j3 = this.f;
        wvbVar.o = j2 + j3;
        wvbVar.l = this.h;
        wvbVar.h = this.i;
        long j4 = wvbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            wvbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            wvbVar.k = max - j3;
        }
        long i0 = egc.i0(j3);
        long j6 = wvbVar.d;
        if (j6 != -9223372036854775807L) {
            wvbVar.d = j6 + i0;
        }
        long j7 = wvbVar.e;
        if (j7 != -9223372036854775807L) {
            wvbVar.e = j7 + i0;
        }
        return wvbVar;
    }
}
