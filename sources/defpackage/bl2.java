package defpackage;
public final class bl2 extends qr4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public bl2(xxb xxbVar, long j, long j2, boolean z) {
        super(xxbVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new cl2(j, 2, j2);
        }
        boolean z2 = false;
        if (xxbVar.h() == 1) {
            wxb m = xxbVar.m(0, new wxb(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new cl2(1);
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
        throw new cl2(0);
    }

    @Override
    public final uxb f(int i, uxb uxbVar, boolean z) {
        this.e.f(0, uxbVar, z);
        long j = uxbVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = uxbVar.a;
        Object obj2 = uxbVar.b;
        ea eaVar = ea.c;
        uxbVar.h(obj, obj2, 0, j3, j, uxbVar.f);
        return uxbVar;
    }

    @Override
    public final wxb m(int i, wxb wxbVar, long j) {
        this.e.m(0, wxbVar, 0L);
        long j2 = wxbVar.o;
        long j3 = this.f;
        wxbVar.o = j2 + j3;
        wxbVar.l = this.h;
        wxbVar.h = this.i;
        long j4 = wxbVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            wxbVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            wxbVar.k = max - j3;
        }
        long i0 = hic.i0(j3);
        long j6 = wxbVar.d;
        if (j6 != -9223372036854775807L) {
            wxbVar.d = j6 + i0;
        }
        long j7 = wxbVar.e;
        if (j7 != -9223372036854775807L) {
            wxbVar.e = j7 + i0;
        }
        return wxbVar;
    }
}
