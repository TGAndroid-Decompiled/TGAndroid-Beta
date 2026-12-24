package defpackage;

import java.util.List;
public final class lb3 extends wcc {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final eb3 l;
    public final s67 m;
    public final m67 n;

    public lb3(long j, long j2, long j3, int i, long j4, long j5, long j6, eb3 eb3Var, s67 s67Var, m67 m67Var) {
        boolean z;
        boolean z2 = eb3Var.d;
        if (m67Var != null) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = eb3Var;
        this.m = s67Var;
        this.n = m67Var;
    }

    @Override
    public final int b(Object obj) {
        int intValue;
        if (!(obj instanceof Integer) || (intValue = ((Integer) obj).intValue() - this.h) < 0 || intValue >= h()) {
            return -1;
        }
        return intValue;
    }

    @Override
    public final tcc f(int i, tcc tccVar, boolean z) {
        String str;
        Integer num;
        alf.j(i, h());
        eb3 eb3Var = this.l;
        if (z) {
            str = eb3Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = eb3Var.d(i);
        long X = ayc.X(eb3Var.b(i).b - eb3Var.b(0).b) - this.i;
        ha haVar = ha.c;
        tccVar.h(str, num, 0, d, X, false);
        return tccVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        alf.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final vcc m(int i, vcc vccVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        ob3 b;
        alf.j(i, 1);
        eb3 eb3Var = this.l;
        boolean z4 = eb3Var.d;
        long j4 = this.k;
        if (z4 && eb3Var.e != -9223372036854775807L && eb3Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = vcc.p;
                    if (!eb3Var.d && eb3Var.e != j2 && eb3Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    vccVar.b(obj, this.m, eb3Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return vccVar;
                }
            }
            long j6 = this.i + j4;
            long d = eb3Var.d(0);
            int i2 = 0;
            while (i2 < eb3Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = eb3Var.d(i2);
            }
            qn8 b2 = eb3Var.b(i2);
            List list = b2.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    j3 = j5;
                    if (((ia) list.get(i3)).b == 2) {
                        break;
                    }
                    i3++;
                    j5 = j3;
                } else {
                    j3 = j5;
                    i3 = -1;
                    break;
                }
            }
            if (i3 != -1 && (b = ((nt9) ((ia) b2.c.get(i3)).c.get(0)).b()) != null && b.W1(d) != j3) {
                j4 = (b.d(b.B0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = vcc.p;
        if (!eb3Var.d) {
        }
        z3 = z2;
        vccVar.b(obj2, this.m, eb3Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return vccVar;
    }
}
