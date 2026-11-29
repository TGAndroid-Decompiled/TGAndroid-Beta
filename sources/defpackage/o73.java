package defpackage;

import java.util.List;
public final class o73 extends cvb {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final h73 l;
    public final dv6 m;
    public final xu6 n;

    public o73(long j, long j2, long j3, int i, long j4, long j5, long j6, h73 h73Var, dv6 dv6Var, xu6 xu6Var) {
        boolean z;
        boolean z2 = h73Var.d;
        if (xu6Var != null) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = h73Var;
        this.m = dv6Var;
        this.n = xu6Var;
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
    public final zub f(int i, zub zubVar, boolean z) {
        String str;
        Integer num;
        kze.j(i, h());
        h73 h73Var = this.l;
        if (z) {
            str = h73Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = h73Var.d(i);
        long T = ifc.T(h73Var.b(i).b - h73Var.b(0).b) - this.i;
        ea eaVar = ea.c;
        zubVar.h(str, num, 0, d, T, false);
        return zubVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        kze.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final bvb m(int i, bvb bvbVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        r73 b;
        kze.j(i, 1);
        h73 h73Var = this.l;
        boolean z4 = h73Var.d;
        long j4 = this.k;
        if (z4 && h73Var.e != -9223372036854775807L && h73Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = bvb.p;
                    if (!h73Var.d && h73Var.e != j2 && h73Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    bvbVar.b(obj, this.m, h73Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return bvbVar;
                }
            }
            long j6 = this.i + j4;
            long d = h73Var.d(0);
            int i2 = 0;
            while (i2 < h73Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = h73Var.d(i2);
            }
            e98 b2 = h73Var.b(i2);
            List list = b2.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    j3 = j5;
                    if (((fa) list.get(i3)).b == 2) {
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
            if (i3 != -1 && (b = ((oe9) ((fa) b2.c.get(i3)).c.get(0)).b()) != null && b.W(d) != j3) {
                j4 = (b.f(b.G(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = bvb.p;
        if (!h73Var.d) {
        }
        z3 = z2;
        bvbVar.b(obj2, this.m, h73Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return bvbVar;
    }
}
