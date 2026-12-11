package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class p9b extends xre {
    public int a;
    public final h9b b;
    public final pa6 c;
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

    public p9b(h9b h9bVar, pa6 pa6Var) {
        this.b = h9bVar;
        this.c = pa6Var;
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
        h9b h9bVar = this.b;
        if (i3 == 13 && h9bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && h9bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - h9bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == h9bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == h9bVar.h) {
                return true;
            }
            if (i == this.g && i2 == h9bVar.r) {
                return true;
            }
            if (i == this.h && i2 == h9bVar.s) {
                return true;
            }
            if (i == this.i && i2 == h9bVar.w) {
                return true;
            }
            if (i == this.j && i2 == h9bVar.x) {
                return true;
            }
            if (i == this.k && i2 == h9bVar.y) {
                return true;
            }
            if (i == this.l && i2 == h9bVar.n) {
                return true;
            }
            if (i == this.m && i2 == h9bVar.E) {
                return true;
            }
            if (i == this.q && i2 == h9bVar.L) {
                return true;
            }
            if (i == this.r && i2 == h9bVar.M) {
                return true;
            }
            if (i == this.s && i2 == h9bVar.N) {
                return true;
            }
            if (i == this.t && i2 == h9bVar.O) {
                return true;
            }
            if (i == this.u && i2 == h9bVar.P) {
                return true;
            }
            if (i == this.v && i2 == h9bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == h9bVar.F) {
                return true;
            }
            if (i == this.o && i2 == h9bVar.G) {
                return true;
            }
            if (i == this.p && i2 == h9bVar.H) {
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
        h9b h9bVar = this.b;
        this.a = h9bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, h9bVar.d(i3));
        }
        this.e = h9bVar.e;
        this.f = h9bVar.h;
        this.g = h9bVar.r;
        this.h = h9bVar.s;
        this.i = h9bVar.w;
        this.j = h9bVar.x;
        this.k = h9bVar.y;
        this.l = h9bVar.n;
        this.m = h9bVar.E;
        this.w = h9bVar.J;
        this.x = h9bVar.K;
        this.n = h9bVar.F;
        this.o = h9bVar.G;
        this.p = h9bVar.H;
        this.q = h9bVar.L;
        this.r = h9bVar.M;
        this.s = h9bVar.N;
        this.t = h9bVar.O;
        this.u = h9bVar.P;
        this.v = h9bVar.Q;
        h9bVar.E();
        pa6 pa6Var = this.c;
        int K0 = pa6Var.K0();
        int M0 = pa6Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (h9bVar.c(K0) != -1 && (m = pa6Var.m(K0)) != null) {
                    j = h9bVar.c(K0);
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
        m58.a(this, true).c(h9bVar);
        if (j != -1) {
            while (true) {
                if (i2 < h9bVar.d0) {
                    if (h9bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                pa6Var.g1(i2, i);
            }
        }
    }
}
