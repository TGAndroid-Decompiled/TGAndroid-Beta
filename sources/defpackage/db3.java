package defpackage;

import java.util.List;
public final class db3 extends awd {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final wa3 l;
    public final l67 m;
    public final f67 n;

    public db3(long j, long j2, long j3, int i, long j4, long j5, long j6, wa3 wa3Var, l67 l67Var, f67 f67Var) {
        boolean z;
        boolean z2 = wa3Var.d;
        if (f67Var != null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = wa3Var;
        this.m = l67Var;
        this.n = f67Var;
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
    public final xvd f(int i, xvd xvdVar, boolean z) {
        String str;
        Integer num;
        i4h.j(i, h());
        wa3 wa3Var = this.l;
        if (z) {
            str = wa3Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = wa3Var.d(i);
        long X = ghe.X(wa3Var.b(i).b - wa3Var.b(0).b) - this.i;
        ha haVar = ha.c;
        xvdVar.h(str, num, 0, d, X, false);
        return xvdVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        i4h.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final zvd m(int i, zvd zvdVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        gb3 b;
        i4h.j(i, 1);
        wa3 wa3Var = this.l;
        boolean z4 = wa3Var.d;
        long j4 = this.k;
        if (z4 && wa3Var.e != -9223372036854775807L && wa3Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = zvd.p;
                    if (!wa3Var.d && wa3Var.e != j2 && wa3Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    zvdVar.b(obj, this.m, wa3Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return zvdVar;
                }
            }
            long j6 = this.i + j4;
            long d = wa3Var.d(0);
            int i2 = 0;
            while (i2 < wa3Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = wa3Var.d(i2);
            }
            mn8 b2 = wa3Var.b(i2);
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
            if (i3 != -1 && (b = ((gt9) ((ia) b2.c.get(i3)).c.get(0)).b()) != null && b.Z1(d) != j3) {
                j4 = (b.f(b.C0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = zvd.p;
        if (!wa3Var.d) {
        }
        z3 = z2;
        zvdVar.b(obj2, this.m, wa3Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return zvdVar;
    }
}
