package defpackage;

import java.math.RoundingMode;
public final class jj2 {
    public final rd0 a;
    public final v7c b;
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

    public jj2(int i, rd0 rd0Var, v7c v7cVar, boolean z) {
        int i2;
        int i3;
        int i4 = rd0Var.d;
        this.a = rd0Var;
        this.f = z;
        int a = rd0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        w2f.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = rd0Var.c;
        String str = hic.a;
        this.e = hic.b0(i4, rd0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = v7cVar;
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

    public final m4a a(int i) {
        return new m4a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final j4a b(long j) {
        if (this.l == 0) {
            m4a m4aVar = new m4a(0L, this.m);
            return new j4a(m4aVar, m4aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = hic.e(this.o, i, true, true);
        if (this.o[e] == i) {
            m4a a = a(e);
            return new j4a(a, a);
        }
        m4a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new j4a(a2, a(i2));
        }
        return new j4a(a2, a2);
    }
}
