package defpackage;

import java.math.RoundingMode;
public final class ek2 {
    public final de0 a;
    public final dcc b;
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

    public ek2(int i, de0 de0Var, dcc dccVar, boolean z) {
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
        k7f.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = de0Var.c;
        String str = nmc.a;
        this.e = nmc.b0(i4, de0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = dccVar;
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

    public final z7a a(int i) {
        return new z7a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final w7a b(long j) {
        if (this.l == 0) {
            z7a z7aVar = new z7a(0L, this.m);
            return new w7a(z7aVar, z7aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = nmc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            z7a a = a(e);
            return new w7a(a, a);
        }
        z7a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new w7a(a2, a(i2));
        }
        return new w7a(a2, a2);
    }
}
