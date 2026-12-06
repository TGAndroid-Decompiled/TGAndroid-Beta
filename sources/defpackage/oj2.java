package defpackage;

import java.math.RoundingMode;
public final class oj2 {
    public final xd0 a;
    public final p9c b;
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

    public oj2(int i, xd0 xd0Var, p9c p9cVar, boolean z) {
        int i2;
        int i3;
        int i4 = xd0Var.d;
        this.a = xd0Var;
        this.f = z;
        int a = xd0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        u4f.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = xd0Var.c;
        String str = dkc.a;
        this.e = dkc.b0(i4, xd0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = p9cVar;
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

    public final e6a a(int i) {
        return new e6a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final b6a b(long j) {
        if (this.l == 0) {
            e6a e6aVar = new e6a(0L, this.m);
            return new b6a(e6aVar, e6aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = dkc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            e6a a = a(e);
            return new b6a(a, a);
        }
        e6a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new b6a(a2, a(i2));
        }
        return new b6a(a2, a2);
    }
}
