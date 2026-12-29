package defpackage;

import java.math.RoundingMode;
public final class pj2 {
    public final te0 a;
    public final e0f b;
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

    public pj2(int i, te0 te0Var, e0f e0fVar, boolean z) {
        int i2;
        int i3;
        int i4 = te0Var.d;
        this.a = te0Var;
        this.f = z;
        int a = te0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        wyh.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = te0Var.c;
        String str = lbf.a;
        this.e = lbf.g0(i4, te0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = e0fVar;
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

    public final d9a a(int i) {
        return new d9a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final a9a b(long j) {
        if (this.l == 0) {
            d9a d9aVar = new d9a(0L, this.m);
            return new a9a(d9aVar, d9aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = lbf.e(this.o, i, true, true);
        if (this.o[e] == i) {
            d9a a = a(e);
            return new a9a(a, a);
        }
        d9a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new a9a(a2, a(i2));
        }
        return new a9a(a2, a2);
    }
}
