package defpackage;

import java.util.List;
public final class b93 extends a2c {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final u83 l;
    public final hz6 m;
    public final bz6 n;

    public b93(long j, long j2, long j3, int i, long j4, long j5, long j6, u83 u83Var, hz6 hz6Var, bz6 bz6Var) {
        boolean z;
        boolean z2 = u83Var.d;
        if (bz6Var != null) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z2 == z);
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = u83Var;
        this.m = hz6Var;
        this.n = bz6Var;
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
    public final x1c f(int i, x1c x1cVar, boolean z) {
        String str;
        Integer num;
        a7f.j(i, h());
        u83 u83Var = this.l;
        if (z) {
            str = u83Var.b(i).a;
            num = Integer.valueOf(this.h + i);
        } else {
            str = null;
            num = null;
        }
        long d = u83Var.d(i);
        long T = gmc.T(u83Var.b(i).b - u83Var.b(0).b) - this.i;
        ha haVar = ha.c;
        x1cVar.h(str, num, 0, d, T, false);
        return x1cVar;
    }

    @Override
    public final int h() {
        return this.l.l.size();
    }

    @Override
    public final Object l(int i) {
        a7f.j(i, h());
        return Integer.valueOf(this.h + i);
    }

    @Override
    public final z1c m(int i, z1c z1cVar, long j) {
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        e93 b;
        a7f.j(i, 1);
        u83 u83Var = this.l;
        boolean z4 = u83Var.d;
        long j4 = this.k;
        if (z4 && u83Var.e != -9223372036854775807L && u83Var.b == -9223372036854775807L) {
            long j5 = 0;
            if (j > 0) {
                j4 += j;
                if (j4 > this.j) {
                    z = true;
                    z2 = false;
                    j4 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                    Object obj = z1c.p;
                    if (!u83Var.d && u83Var.e != j2 && u83Var.b == j2) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    z1cVar.b(obj, this.m, u83Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
                    return z1cVar;
                }
            }
            long j6 = this.i + j4;
            long d = u83Var.d(0);
            int i2 = 0;
            while (i2 < u83Var.l.size() - 1 && j6 >= d) {
                j6 -= d;
                i2++;
                d = u83Var.d(i2);
            }
            if8 b2 = u83Var.b(i2);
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
            if (i3 != -1 && (b = ((sk9) ((ia) b2.c.get(i3)).c.get(0)).b()) != null && b.Z1(d) != j3) {
                j4 = (b.c(b.A0(j6, d)) + j4) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        z2 = false;
        Object obj2 = z1c.p;
        if (!u83Var.d) {
        }
        z3 = z2;
        z1cVar.b(obj2, this.m, u83Var, this.e, this.f, this.g, true, z3, this.n, j4, this.j, 0, h() - 1, this.i);
        return z1cVar;
    }
}
