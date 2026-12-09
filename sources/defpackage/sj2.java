package defpackage;

import java.math.RoundingMode;
public final class sj2 {
    public final ce0 a;
    public final jac b;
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

    public sj2(int i, ce0 ce0Var, jac jacVar, boolean z) {
        int i2;
        int i3;
        int i4 = ce0Var.d;
        this.a = ce0Var;
        this.f = z;
        int a = ce0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        p5f.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = ce0Var.c;
        String str = wkc.a;
        this.e = wkc.b0(i4, ce0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = jacVar;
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

    public final y6a a(int i) {
        return new y6a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final v6a b(long j) {
        if (this.l == 0) {
            y6a y6aVar = new y6a(0L, this.m);
            return new v6a(y6aVar, y6aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = wkc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            y6a a = a(e);
            return new v6a(a, a);
        }
        y6a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new v6a(a2, a(i2));
        }
        return new v6a(a2, a2);
    }
}
