package defpackage;

import java.util.List;
public final class m73 extends cxb {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final f73 l;
    public final jw6 m;
    public final dw6 n;

    public m73(long j, long j2, long j3, int i, long j4, long j5, long j6, f73 f73Var, jw6 jw6Var, dw6 dw6Var) {
        boolean z;
        boolean z2 = f73Var.d;
        if (dw6Var != null) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = f73Var;
        this.m = jw6Var;
        this.n = dw6Var;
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
    public final zwb f(int i, zwb zwbVar, boolean z) {
        String str;
        Integer num;
        x1f.j(i, h());
        f73 f73Var = this.l;
        if (z) {
            str = f73Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = f73Var.d(i);
        long T = jhc.T(f73Var.b(i).b - f73Var.b(0).b) - this.i;
        da daVar = da.c;
        zwbVar.h(str, num, 0, d, T, false);
        return zwbVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        x1f.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final bxb m(int i, bxb bxbVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        p73 b;
        x1f.j(i, 1);
        f73 f73Var = this.l;
        boolean z4 = f73Var.d;
        long j4 = this.k;
        if (z4 && f73Var.e != -9223372036854775807L && f73Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = bxb.p;
                    if (!f73Var.d && f73Var.e != j2 && f73Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    bxbVar.b(obj, this.m, f73Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return bxbVar;
                }
            }
            long j6 = this.i + j4;
            long d = f73Var.d(0);
            int i2 = 0;
            while (i2 < f73Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = f73Var.d(i2);
            }
            eb8 b2 = f73Var.b(i2);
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
            if (i3 != -1 && (b = ((pg9) ((ea) b2.c.get(i3)).c.get(0)).b()) != null && b.b0(d) != j3) {
                j4 = (b.f(b.K(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = bxb.p;
        if (!f73Var.d) {
        }
        z3 = z2;
        bxbVar.b(obj2, this.m, f73Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return bxbVar;
    }
}
