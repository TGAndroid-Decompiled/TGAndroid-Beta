package defpackage;

import java.util.List;
public final class p63 extends qub {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final i63 l;
    public final ju6 m;
    public final du6 n;

    public p63(long j, long j2, long j3, int i, long j4, long j5, long j6, i63 i63Var, ju6 ju6Var, du6 du6Var) {
        boolean z;
        boolean z2 = i63Var.d;
        if (du6Var != null) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = i63Var;
        this.m = ju6Var;
        this.n = du6Var;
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
    public final nub f(int i, nub nubVar, boolean z) {
        String str;
        Integer num;
        yye.j(i, h());
        i63 i63Var = this.l;
        if (z) {
            str = i63Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = i63Var.d(i);
        long T = xec.T(i63Var.b(i).b - i63Var.b(0).b) - this.i;
        da daVar = da.c;
        nubVar.h(str, num, 0, d, T, false);
        return nubVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        yye.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final pub m(int i, pub pubVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        s63 b;
        yye.j(i, 1);
        i63 i63Var = this.l;
        boolean z4 = i63Var.d;
        long j4 = this.k;
        if (z4 && i63Var.e != -9223372036854775807L && i63Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = pub.p;
                    if (!i63Var.d && i63Var.e != j2 && i63Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    pubVar.b(obj, this.m, i63Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return pubVar;
                }
            }
            long j6 = this.i + j4;
            long d = i63Var.d(0);
            int i2 = 0;
            while (i2 < i63Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = i63Var.d(i2);
            }
            t88 b2 = i63Var.b(i2);
            List list = b2.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    j3 = j5;
                    if (((ea) list.get(i3)).b == 2) {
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
            if (i3 != -1 && (b = ((ee9) ((ea) b2.c.get(i3)).c.get(0)).b()) != null && b.Y(d) != j3) {
                j4 = (b.f(b.I(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = pub.p;
        if (!i63Var.d) {
        }
        z3 = z2;
        pubVar.b(obj2, this.m, i63Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return pubVar;
    }
}
