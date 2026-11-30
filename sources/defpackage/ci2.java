package defpackage;

import java.math.RoundingMode;
public final class ci2 {
    public final uc0 a;
    public final o4c b;
    public final int c;
    public final int d;
    public final long e;
    public final boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public long[] n;
    public int[] o;

    public ci2(int i, uc0 uc0Var, o4c o4cVar, boolean z) {
        int i2;
        int i3;
        int i4 = uc0Var.d;
        this.a = uc0Var;
        this.f = z;
        int a = uc0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        yye.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = uc0Var.c;
        String str = xec.a;
        this.e = xec.b0(i4, uc0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = o4cVar;
        if (a == 2) {
            i3 = i5 | 1650720768;
        } else {
            i3 = -1;
        }
        this.d = i3;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i4;
    }

    public final m1a a(int i) {
        return new m1a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final j1a b(long j) {
        if (this.l == 0) {
            m1a m1aVar = new m1a(0L, this.m);
            return new j1a(m1aVar, m1aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = xec.e(this.o, i, true, true);
        if (this.o[e] == i) {
            m1a a = a(e);
            return new j1a(a, a);
        }
        m1a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new j1a(a2, a(i2));
        }
        return new j1a(a2, a2);
    }
}
