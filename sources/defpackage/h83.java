package defpackage;

import java.util.List;
public final class h83 extends dqe {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final a83 l;
    public final u07 m;
    public final o07 n;

    public h83(long j, long j2, long j3, int i, long j4, long j5, long j6, a83 a83Var, u07 u07Var, o07 o07Var) {
        boolean z;
        boolean z2 = a83Var.d;
        if (o07Var != null) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = a83Var;
        this.m = u07Var;
        this.n = o07Var;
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
    public final aqe f(int i, aqe aqeVar, boolean z) {
        String str;
        Integer num;
        wyh.j(i, h());
        a83 a83Var = this.l;
        if (z) {
            str = a83Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = a83Var.d(i);
        long X = lbf.X(a83Var.b(i).b - a83Var.b(0).b) - this.i;
        fa faVar = fa.c;
        aqeVar.h(str, num, 0, d, X, false);
        return aqeVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        wyh.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final cqe m(int i, cqe cqeVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        k83 c;
        wyh.j(i, 1);
        a83 a83Var = this.l;
        boolean z4 = a83Var.d;
        long j4 = this.k;
        if (z4 && a83Var.e != -9223372036854775807L && a83Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = cqe.p;
                    if (!a83Var.d && a83Var.e != j2 && a83Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    cqeVar.b(obj, this.m, a83Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return cqeVar;
                }
            }
            long j6 = this.i + j4;
            long d = a83Var.d(0);
            int i2 = 0;
            while (i2 < a83Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = a83Var.d(i2);
            }
            ah8 b = a83Var.b(i2);
            List list = b.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    j3 = j5;
                    if (((ga) list.get(i3)).b == 2) {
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
            if (i3 != -1 && (c = ((tl9) ((ga) b.c.get(i3)).c.get(0)).c()) != null && c.N0(d) != j3) {
                j4 = (c.b(c.p0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = cqe.p;
        if (!a83Var.d) {
        }
        z3 = z2;
        cqeVar.b(obj2, this.m, a83Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return cqeVar;
    }
}
