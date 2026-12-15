package defpackage;

import java.math.RoundingMode;
public final class ek2 {
    public final de0 a;
    public final wbc b;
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

    public ek2(int i, de0 de0Var, wbc wbcVar, boolean z) {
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
        a7f.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = de0Var.c;
        String str = gmc.a;
        this.e = gmc.b0(i4, de0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = wbcVar;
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

    public final w7a a(int i) {
        return new w7a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final t7a b(long j) {
        if (this.l == 0) {
            w7a w7aVar = new w7a(0L, this.m);
            return new t7a(w7aVar, w7aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = gmc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            w7a a = a(e);
            return new t7a(a, a);
        }
        w7a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new t7a(a2, a(i2));
        }
        return new t7a(a2, a2);
    }
}
