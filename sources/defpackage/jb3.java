package defpackage;

import java.util.List;
public final class jb3 extends lbc {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final cb3 l;
    public final d67 m;
    public final x57 n;

    public jb3(long j, long j2, long j3, int i, long j4, long j5, long j6, cb3 cb3Var, d67 d67Var, x57 x57Var) {
        boolean z;
        boolean z2 = cb3Var.d;
        if (x57Var != null) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = cb3Var;
        this.m = d67Var;
        this.n = x57Var;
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
    public final ibc f(int i, ibc ibcVar, boolean z) {
        String str;
        Integer num;
        tjf.j(i, h());
        cb3 cb3Var = this.l;
        if (z) {
            str = cb3Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = cb3Var.d(i);
        long X = swc.X(cb3Var.b(i).b - cb3Var.b(0).b) - this.i;
        ha haVar = ha.c;
        ibcVar.h(str, num, 0, d, X, false);
        return ibcVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        tjf.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final kbc m(int i, kbc kbcVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        mb3 b;
        tjf.j(i, 1);
        cb3 cb3Var = this.l;
        boolean z4 = cb3Var.d;
        long j4 = this.k;
        if (z4 && cb3Var.e != -9223372036854775807L && cb3Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = kbc.p;
                    if (!cb3Var.d && cb3Var.e != j2 && cb3Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    kbcVar.b(obj, this.m, cb3Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return kbcVar;
                }
            }
            long j6 = this.i + j4;
            long d = cb3Var.d(0);
            int i2 = 0;
            while (i2 < cb3Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = cb3Var.d(i2);
            }
            qm8 b2 = cb3Var.b(i2);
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
            if (i3 != -1 && (b = ((ns9) ((ia) b2.c.get(i3)).c.get(0)).b()) != null && b.W1(d) != j3) {
                j4 = (b.d(b.A0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = kbc.p;
        if (!cb3Var.d) {
        }
        z3 = z2;
        kbcVar.b(obj2, this.m, cb3Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return kbcVar;
    }
}
