package defpackage;

import java.math.RoundingMode;
public final class di2 {
    public final uc0 a;
    public final v5c b;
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

    public di2(int i, uc0 uc0Var, v5c v5cVar, boolean z) {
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
        u0f.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = uc0Var.c;
        String str = egc.a;
        this.e = egc.b0(i4, uc0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = v5cVar;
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

    public final t2a a(int i) {
        return new t2a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final q2a b(long j) {
        if (this.l == 0) {
            t2a t2aVar = new t2a(0L, this.m);
            return new q2a(t2aVar, t2aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = egc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            t2a a = a(e);
            return new q2a(a, a);
        }
        t2a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new q2a(a2, a(i2));
        }
        return new q2a(a2, a2);
    }
}
