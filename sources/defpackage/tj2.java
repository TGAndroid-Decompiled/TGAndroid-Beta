package defpackage;
public final class tj2 extends dr4 {
    public final long f;
    public final long g;
    public final long h;
    public final boolean i;

    public tj2(zye zyeVar, long j, long j2, boolean z) {
        super(zyeVar);
        long max;
        int i = (j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1));
        if (i != 0 && j2 < j) {
            throw new uj2(j, 2, j2);
        }
        boolean z2 = false;
        if (zyeVar.h() == 1) {
            yye m = zyeVar.m(0, new yye(), 0L);
            long max2 = Math.max(0L, j);
            if (!z && !m.j && max2 != 0 && !m.g) {
                throw new uj2(1);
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
        throw new uj2(0);
    }

    @Override
    public final wye f(int i, wye wyeVar, boolean z) {
        this.e.f(0, wyeVar, z);
        long j = wyeVar.e - this.f;
        long j2 = this.h;
        long j3 = -9223372036854775807L;
        if (j2 != -9223372036854775807L) {
            j3 = j2 - j;
        }
        Object obj = wyeVar.a;
        Object obj2 = wyeVar.b;
        ha haVar = ha.c;
        wyeVar.h(obj, obj2, 0, j3, j, wyeVar.f);
        return wyeVar;
    }

    @Override
    public final yye m(int i, yye yyeVar, long j) {
        this.e.m(0, yyeVar, 0L);
        long j2 = yyeVar.o;
        long j3 = this.f;
        yyeVar.o = j2 + j3;
        yyeVar.l = this.h;
        yyeVar.h = this.i;
        long j4 = yyeVar.k;
        if (j4 != -9223372036854775807L) {
            long max = Math.max(j4, j3);
            yyeVar.k = max;
            long j5 = this.g;
            if (j5 != -9223372036854775807L) {
                max = Math.min(max, j5);
            }
            yyeVar.k = max - j3;
        }
        long n0 = pjf.n0(j3);
        long j6 = yyeVar.d;
        if (j6 != -9223372036854775807L) {
            yyeVar.d = j6 + n0;
        }
        long j7 = yyeVar.e;
        if (j7 != -9223372036854775807L) {
            yyeVar.e = j7 + n0;
        }
        return yyeVar;
    }
}
