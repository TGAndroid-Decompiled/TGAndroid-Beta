package defpackage;

import java.math.RoundingMode;
public final class hl2 {
    public final oe0 a;
    public final rkc b;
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

    public hl2(int i, oe0 oe0Var, rkc rkcVar, boolean z) {
        int i2;
        int i3;
        int i4 = oe0Var.d;
        this.a = oe0Var;
        this.f = z;
        int a = oe0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        nif.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = oe0Var.c;
        String str = ovc.a;
        this.e = ovc.g0(i4, oe0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = rkcVar;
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

    public final ufa a(int i) {
        return new ufa((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final rfa b(long j) {
        if (this.l == 0) {
            ufa ufaVar = new ufa(0L, this.m);
            return new rfa(ufaVar, ufaVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = ovc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            ufa a = a(e);
            return new rfa(a, a);
        }
        ufa a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new rfa(a2, a(i2));
        }
        return new rfa(a2, a2);
    }
}
