package defpackage;
public final class un2 extends px4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public un2(awd awdVar, long j, long j2, boolean z) {
        super(awdVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new vn2(j, 2, j2);
        }
        boolean z2 = false;
        if (awdVar.h() == 1) {
            zvd m = awdVar.m(0, new zvd(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new vn2(1);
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
        throw new vn2(0);
    }

    @Override
    public final xvd f(int i, xvd xvdVar, boolean z) {
        this.e.f(0, xvdVar, z);
        long j = xvdVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = xvdVar.a;
        Object obj2 = xvdVar.b;
        ha haVar = ha.c;
        xvdVar.h(obj, obj2, 0, j3, j, xvdVar.f);
        return xvdVar;
    }

    @Override
    public final zvd m(int i, zvd zvdVar, long j) {
        this.e.m(0, zvdVar, 0L);
        long j2 = zvdVar.o;
        long j3 = this.f;
        zvdVar.o = j2 + j3;
        zvdVar.l = this.h;
        zvdVar.h = this.i;
        long j4 = zvdVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            zvdVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            zvdVar.k = max - j3;
        }
        long n0 = ghe.n0(j3);
        long j6 = zvdVar.d;
        if (j6 != -9223372036854775807L) {
            zvdVar.d = j6 + n0;
        }
        long j7 = zvdVar.e;
        if (j7 != -9223372036854775807L) {
            zvdVar.e = j7 + n0;
        }
        return zvdVar;
    }
}
