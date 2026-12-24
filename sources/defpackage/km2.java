package defpackage;

import java.math.RoundingMode;
public final class km2 {
    public final of0 a;
    public final vmc b;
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

    public km2(int i, of0 of0Var, vmc vmcVar, boolean z) {
        int i2;
        int i3;
        int i4 = of0Var.d;
        this.a = of0Var;
        this.f = z;
        int a = of0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        alf.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = of0Var.c;
        String str = ayc.a;
        this.e = ayc.g0(i4, of0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = vmcVar;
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

    public final kha a(int i) {
        return new kha((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final hha b(long j) {
        if (this.l == 0) {
            kha khaVar = new kha(0L, this.m);
            return new hha(khaVar, khaVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = ayc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            kha a = a(e);
            return new hha(a, a);
        }
        kha a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new hha(a2, a(i2));
        }
        return new hha(a2, a2);
    }
}
