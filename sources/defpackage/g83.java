package defpackage;

import java.util.List;
public final class g83 extends wxb {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final z73 l;
    public final dx6 m;
    public final xw6 n;

    public g83(long j, long j2, long j3, int i, long j4, long j5, long j6, z73 z73Var, dx6 dx6Var, xw6 xw6Var) {
        boolean z;
        boolean z2 = z73Var.d;
        if (xw6Var != null) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z73Var;
        this.m = dx6Var;
        this.n = xw6Var;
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
    public final txb f(int i, txb txbVar, boolean z) {
        String str;
        Integer num;
        v2f.j(i, h());
        z73 z73Var = this.l;
        if (z) {
            str = z73Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = z73Var.d(i);
        long T = hic.T(z73Var.b(i).b - z73Var.b(0).b) - this.i;
        ea eaVar = ea.c;
        txbVar.h(str, num, 0, d, T, false);
        return txbVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        v2f.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final vxb m(int i, vxb vxbVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        j83 b;
        v2f.j(i, 1);
        z73 z73Var = this.l;
        boolean z4 = z73Var.d;
        long j4 = this.k;
        if (z4 && z73Var.e != -9223372036854775807L && z73Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = vxb.p;
                    if (!z73Var.d && z73Var.e != j2 && z73Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    vxbVar.b(obj, this.m, z73Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return vxbVar;
                }
            }
            long j6 = this.i + j4;
            long d = z73Var.d(0);
            int i2 = 0;
            while (i2 < z73Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = z73Var.d(i2);
            }
            vb8 b2 = z73Var.b(i2);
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
            if (i3 != -1 && (b = ((fh9) ((fa) b2.c.get(i3)).c.get(0)).b()) != null && b.W(d) != j3) {
                j4 = (b.f(b.w(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = vxb.p;
        if (!z73Var.d) {
        }
        z3 = z2;
        vxbVar.b(obj2, this.m, z73Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return vxbVar;
    }
}
