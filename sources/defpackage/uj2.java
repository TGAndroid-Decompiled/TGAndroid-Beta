package defpackage;
public final class uj2 extends vp4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public uj2(qub qubVar, long j, long j2, boolean z) {
        super(qubVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new vj2(j, 2, j2);
        }
        boolean z2 = false;
        if (qubVar.h() == 1) {
            pub m = qubVar.m(0, new pub(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new vj2(1);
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
        throw new vj2(0);
    }

    @Override
    public final nub f(int i, nub nubVar, boolean z) {
        this.e.f(0, nubVar, z);
        long j = nubVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = nubVar.a;
        Object obj2 = nubVar.b;
        da daVar = da.c;
        nubVar.h(obj, obj2, 0, j3, j, nubVar.f);
        return nubVar;
    }

    @Override
    public final pub m(int i, pub pubVar, long j) {
        this.e.m(0, pubVar, 0L);
        long j2 = pubVar.o;
        long j3 = this.f;
        pubVar.o = j2 + j3;
        pubVar.l = this.h;
        pubVar.h = this.i;
        long j4 = pubVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            pubVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            pubVar.k = max - j3;
        }
        long i0 = xec.i0(j3);
        long j6 = pubVar.d;
        if (j6 != -9223372036854775807L) {
            pubVar.d = j6 + i0;
        }
        long j7 = pubVar.e;
        if (j7 != -9223372036854775807L) {
            pubVar.e = j7 + i0;
        }
        return pubVar;
    }
}
