package defpackage;

import java.util.List;
public final class p83 extends o0c {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final i83 l;
    public final yy6 m;
    public final sy6 n;

    public p83(long j, long j2, long j3, int i, long j4, long j5, long j6, i83 i83Var, yy6 yy6Var, sy6 sy6Var) {
        boolean z;
        boolean z2 = i83Var.d;
        if (sy6Var != null) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = i83Var;
        this.m = yy6Var;
        this.n = sy6Var;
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
    public final l0c f(int i, l0c l0cVar, boolean z) {
        String str;
        Integer num;
        p5f.j(i, h());
        i83 i83Var = this.l;
        if (z) {
            str = i83Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = i83Var.d(i);
        long T = wkc.T(i83Var.b(i).b - i83Var.b(0).b) - this.i;
        ga gaVar = ga.c;
        l0cVar.h(str, num, 0, d, T, false);
        return l0cVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        p5f.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final n0c m(int i, n0c n0cVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        s83 b;
        p5f.j(i, 1);
        i83 i83Var = this.l;
        boolean z4 = i83Var.d;
        long j4 = this.k;
        if (z4 && i83Var.e != -9223372036854775807L && i83Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = n0c.p;
                    if (!i83Var.d && i83Var.e != j2 && i83Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    n0cVar.b(obj, this.m, i83Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return n0cVar;
                }
            }
            long j6 = this.i + j4;
            long d = i83Var.d(0);
            int i2 = 0;
            while (i2 < i83Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = i83Var.d(i2);
            }
            pe8 b2 = i83Var.b(i2);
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
            if (i3 != -1 && (b = ((ak9) ((ha) b2.c.get(i3)).c.get(0)).b()) != null && b.X(d) != j3) {
                j4 = (b.e(b.I(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = n0c.p;
        if (!i83Var.d) {
        }
        z3 = z2;
        n0cVar.b(obj2, this.m, i83Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return n0cVar;
    }
}
