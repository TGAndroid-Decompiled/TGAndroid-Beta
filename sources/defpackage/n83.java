package defpackage;

import java.util.List;
public final class n83 extends j0c {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final g83 l;
    public final my6 m;
    public final gy6 n;

    public n83(long j, long j2, long j3, int i, long j4, long j5, long j6, g83 g83Var, my6 my6Var, gy6 gy6Var) {
        boolean z;
        boolean z2 = g83Var.d;
        if (gy6Var != null) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = g83Var;
        this.m = my6Var;
        this.n = gy6Var;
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
    public final g0c f(int i, g0c g0cVar, boolean z) {
        String str;
        Integer num;
        g5f.j(i, h());
        g83 g83Var = this.l;
        if (z) {
            str = g83Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = g83Var.d(i);
        long T = nkc.T(g83Var.b(i).b - g83Var.b(0).b) - this.i;
        ga gaVar = ga.c;
        g0cVar.h(str, num, 0, d, T, false);
        return g0cVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        g5f.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final i0c m(int i, i0c i0cVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        q83 b;
        g5f.j(i, 1);
        g83 g83Var = this.l;
        boolean z4 = g83Var.d;
        long j4 = this.k;
        if (z4 && g83Var.e != -9223372036854775807L && g83Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = i0c.p;
                    if (!g83Var.d && g83Var.e != j2 && g83Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    i0cVar.b(obj, this.m, g83Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return i0cVar;
                }
            }
            long j6 = this.i + j4;
            long d = g83Var.d(0);
            int i2 = 0;
            while (i2 < g83Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = g83Var.d(i2);
            }
            ge8 b2 = g83Var.b(i2);
            List list = b2.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    j3 = j5;
                    if (((ha) list.get(i3)).b == 2) {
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
            if (i3 != -1 && (b = ((rj9) ((ha) b2.c.get(i3)).c.get(0)).b()) != null && b.S(d) != j3) {
                j4 = (b.e(b.D(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = i0c.p;
        if (!g83Var.d) {
        }
        z3 = z2;
        i0cVar.b(obj2, this.m, g83Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return i0cVar;
    }
}
