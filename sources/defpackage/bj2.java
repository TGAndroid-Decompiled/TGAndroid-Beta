package defpackage;

import java.math.RoundingMode;
public final class bj2 {
    public final ud0 a;
    public final y4c b;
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

    public bj2(int i, ud0 ud0Var, y4c y4cVar, boolean z) {
        int i2;
        int i3;
        int i4 = ud0Var.d;
        this.a = ud0Var;
        this.f = z;
        int a = ud0Var.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        kze.f(z2);
        if (a == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        int i5 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = i2 | i5;
        long j = ud0Var.c;
        String str = ifc.a;
        this.e = ifc.b0(i4, ud0Var.b * 1000000, j, RoundingMode.DOWN);
        this.b = y4cVar;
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

    public final u1a a(int i) {
        return new u1a((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final r1a b(long j) {
        if (this.l == 0) {
            u1a u1aVar = new u1a(0L, this.m);
            return new r1a(u1aVar, u1aVar);
        }
        int i = (int) (j / (this.e / this.g));
        int e = ifc.e(this.o, i, true, true);
        if (this.o[e] == i) {
            u1a a = a(e);
            return new r1a(a, a);
        }
        u1a a2 = a(e);
        int i2 = e + 1;
        if (i2 < this.n.length) {
            return new r1a(a2, a(i2));
        }
        return new r1a(a2, a2);
    }
}
