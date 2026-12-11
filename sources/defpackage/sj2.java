package defpackage;

import java.math.RoundingMode;
public final class sj2 {
    public final ce0 a;
    public final dac b;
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

    public sj2(int i, ce0 ce0Var, dac dacVar, boolean z) {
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
        g5f.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = ce0Var.c;
        String str = nkc.a;
        this.e = nkc.b0(i4, ce0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = dacVar;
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

    public final s6a a(int i) {
        return new s6a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final p6a b(long j) {
        if (this.l == 0) {
            s6a s6aVar = new s6a(0L, this.m);
            return new p6a(s6aVar, s6aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = nkc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            s6a a = a(e);
            return new p6a(a, a);
        }
        s6a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new p6a(a2, a(i2));
        }
        return new p6a(a2, a2);
    }
}
