package defpackage;

import java.math.RoundingMode;
public final class ek2 {
    public final de0 a;
    public final fcc b;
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

    public ek2(int i, de0 de0Var, fcc fccVar, boolean z) {
        int i2;
        int i3;
        int i4 = de0Var.d;
        this.a = de0Var;
        this.f = z;
        int a = de0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        m7f.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = de0Var.c;
        String str = pmc.a;
        this.e = pmc.b0(i4, de0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = fccVar;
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

    public final a8a a(int i) {
        return new a8a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final x7a b(long j) {
        if (this.l == 0) {
            a8a a8aVar = new a8a(0L, this.m);
            return new x7a(a8aVar, a8aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = pmc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            a8a a = a(e);
            return new x7a(a, a);
        }
        a8a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new x7a(a2, a(i2));
        }
        return new x7a(a2, a2);
    }
}
