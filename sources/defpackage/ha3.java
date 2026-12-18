package defpackage;

import java.util.List;
public final class ha3 extends uac {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final aa3 l;
    public final g57 m;
    public final a57 n;

    public ha3(long j, long j2, long j3, int i, long j4, long j5, long j6, aa3 aa3Var, g57 g57Var, a57 a57Var) {
        boolean z;
        boolean z2 = aa3Var.d;
        if (a57Var != null) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = aa3Var;
        this.m = g57Var;
        this.n = a57Var;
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
    public final rac f(int i, rac racVar, boolean z) {
        String str;
        Integer num;
        nif.j(i, h());
        aa3 aa3Var = this.l;
        if (z) {
            str = aa3Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = aa3Var.d(i);
        long X = ovc.X(aa3Var.b(i).b - aa3Var.b(0).b) - this.i;
        ha haVar = ha.c;
        racVar.h(str, num, 0, d, X, false);
        return racVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        nif.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final tac m(int i, tac tacVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        ka3 b;
        nif.j(i, 1);
        aa3 aa3Var = this.l;
        boolean z4 = aa3Var.d;
        long j4 = this.k;
        if (z4 && aa3Var.e != -9223372036854775807L && aa3Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = tac.p;
                    if (!aa3Var.d && aa3Var.e != j2 && aa3Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    tacVar.b(obj, this.m, aa3Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return tacVar;
                }
            }
            long j6 = this.i + j4;
            long d = aa3Var.d(0);
            int i2 = 0;
            while (i2 < aa3Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = aa3Var.d(i2);
            }
            em8 b2 = aa3Var.b(i2);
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
            if (i3 != -1 && (b = ((vr9) ((ia) b2.c.get(i3)).c.get(0)).b()) != null && b.n1(d) != j3) {
                j4 = (b.d(b.n0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = tac.p;
        if (!aa3Var.d) {
        }
        z3 = z2;
        tacVar.b(obj2, this.m, aa3Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return tacVar;
    }
}
