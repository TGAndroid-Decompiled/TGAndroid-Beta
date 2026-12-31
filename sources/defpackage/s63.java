package defpackage;

import java.util.List;
public final class s63 extends zye {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final l63 l;
    public final ww6 m;
    public final rw6 n;

    public s63(long j, long j2, long j3, int i, long j4, long j5, long j6, l63 l63Var, ww6 ww6Var, rw6 rw6Var) {
        boolean z;
        boolean z2 = l63Var.d;
        if (rw6Var != null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = l63Var;
        this.m = ww6Var;
        this.n = rw6Var;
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
    public final wye f(int i, wye wyeVar, boolean z) {
        String str;
        Integer num;
        a7i.j(i, h());
        l63 l63Var = this.l;
        if (z) {
            str = l63Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = l63Var.d(i);
        long X = pjf.X(l63Var.b(i).b - l63Var.b(0).b) - this.i;
        ha haVar = ha.c;
        wyeVar.h(str, num, 0, d, X, false);
        return wyeVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        a7i.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final yye m(int i, yye yyeVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        v63 c;
        a7i.j(i, 1);
        l63 l63Var = this.l;
        boolean z4 = l63Var.d;
        long j4 = this.k;
        if (z4 && l63Var.e != -9223372036854775807L && l63Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = yye.p;
                    if (!l63Var.d && l63Var.e != j2 && l63Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    yyeVar.b(obj, this.m, l63Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return yyeVar;
                }
            }
            long j6 = this.i + j4;
            long d = l63Var.d(0);
            int i2 = 0;
            while (i2 < l63Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = l63Var.d(i2);
            }
            ec8 b = l63Var.b(i2);
            List list = b.c;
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
            if (i3 != -1 && (c = ((ig9) ((ia) b.c.get(i3)).c.get(0)).c()) != null && c.q0(d) != j3) {
                j4 = (c.a(c.y(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = yye.p;
        if (!l63Var.d) {
        }
        z3 = z2;
        yyeVar.b(obj2, this.m, l63Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return yyeVar;
    }
}
