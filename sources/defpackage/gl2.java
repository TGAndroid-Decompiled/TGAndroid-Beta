package defpackage;
public final class gl2 extends rt4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public gl2(dqe dqeVar, long j, long j2, boolean z) {
        super(dqeVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new hl2(j, 2, j2);
        }
        boolean z2 = false;
        if (dqeVar.h() == 1) {
            cqe m = dqeVar.m(0, new cqe(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new hl2(1);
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
        throw new hl2(0);
    }

    @Override
    public final aqe f(int i, aqe aqeVar, boolean z) {
        this.e.f(0, aqeVar, z);
        long j = aqeVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = aqeVar.a;
        Object obj2 = aqeVar.b;
        fa faVar = fa.c;
        aqeVar.h(obj, obj2, 0, j3, j, aqeVar.f);
        return aqeVar;
    }

    @Override
    public final cqe m(int i, cqe cqeVar, long j) {
        this.e.m(0, cqeVar, 0L);
        long j2 = cqeVar.o;
        long j3 = this.f;
        cqeVar.o = j2 + j3;
        cqeVar.l = this.h;
        cqeVar.h = this.i;
        long j4 = cqeVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            cqeVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            cqeVar.k = max - j3;
        }
        long n0 = lbf.n0(j3);
        long j6 = cqeVar.d;
        if (j6 != -9223372036854775807L) {
            cqeVar.d = j6 + n0;
        }
        long j7 = cqeVar.e;
        if (j7 != -9223372036854775807L) {
            cqeVar.e = j7 + n0;
        }
        return cqeVar;
    }
}
