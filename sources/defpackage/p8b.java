package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class p8b extends hre {
    public int a;
    public final h8b b;
    public final g96 c;
    public final SparseIntArray d = new SparseIntArray();
    public int e = -1;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;
    public int v = -1;
    public int w = -1;
    public int x = -1;

    public p8b(h8b h8bVar, g96 g96Var) {
        this.b = h8bVar;
        this.c = g96Var;
    }

    @Override
    public final boolean a(int i, int i2) {
        if (this.d.get(i) == this.b.d(i2)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        h8b h8bVar = this.b;
        if (i3 == 13 && h8bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && h8bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - h8bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == h8bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == h8bVar.h) {
                return true;
            }
            if (i == this.g && i2 == h8bVar.r) {
                return true;
            }
            if (i == this.h && i2 == h8bVar.s) {
                return true;
            }
            if (i == this.i && i2 == h8bVar.w) {
                return true;
            }
            if (i == this.j && i2 == h8bVar.x) {
                return true;
            }
            if (i == this.k && i2 == h8bVar.y) {
                return true;
            }
            if (i == this.l && i2 == h8bVar.n) {
                return true;
            }
            if (i == this.m && i2 == h8bVar.E) {
                return true;
            }
            if (i == this.q && i2 == h8bVar.L) {
                return true;
            }
            if (i == this.r && i2 == h8bVar.M) {
                return true;
            }
            if (i == this.s && i2 == h8bVar.N) {
                return true;
            }
            if (i == this.t && i2 == h8bVar.O) {
                return true;
            }
            if (i == this.u && i2 == h8bVar.P) {
                return true;
            }
            if (i == this.v && i2 == h8bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == h8bVar.F) {
                return true;
            }
            if (i == this.o && i2 == h8bVar.G) {
                return true;
            }
            if (i == this.p && i2 == h8bVar.H) {
                return true;
            }
            return false;
        }
    }

    @Override
    public final int c() {
        return this.b.d0;
    }

    @Override
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        h8b h8bVar = this.b;
        this.a = h8bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, h8bVar.d(i3));
        }
        this.e = h8bVar.e;
        this.f = h8bVar.h;
        this.g = h8bVar.r;
        this.h = h8bVar.s;
        this.i = h8bVar.w;
        this.j = h8bVar.x;
        this.k = h8bVar.y;
        this.l = h8bVar.n;
        this.m = h8bVar.E;
        this.w = h8bVar.J;
        this.x = h8bVar.K;
        this.n = h8bVar.F;
        this.o = h8bVar.G;
        this.p = h8bVar.H;
        this.q = h8bVar.L;
        this.r = h8bVar.M;
        this.s = h8bVar.N;
        this.t = h8bVar.O;
        this.u = h8bVar.P;
        this.v = h8bVar.Q;
        h8bVar.E();
        g96 g96Var = this.c;
        int K0 = g96Var.K0();
        int M0 = g96Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (h8bVar.c(K0) != -1 && (m = g96Var.m(K0)) != null) {
                    j = h8bVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            } else {
                i = 0;
                j = -1;
                break;
            }
        }
        j48.a(this, true).c(h8bVar);
        if (j != -1) {
            while (true) {
                if (i2 < h8bVar.d0) {
                    if (h8bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                g96Var.g1(i2, i);
            }
        }
    }
}
