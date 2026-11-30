package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class d5b extends lne {
    public int a;
    public final v4b b;
    public final e76 c;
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

    public d5b(v4b v4bVar, e76 e76Var) {
        this.b = v4bVar;
        this.c = e76Var;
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
        v4b v4bVar = this.b;
        if (i3 == 13 && v4bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && v4bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - v4bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == v4bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == v4bVar.h) {
                return true;
            }
            if (i == this.g && i2 == v4bVar.r) {
                return true;
            }
            if (i == this.h && i2 == v4bVar.s) {
                return true;
            }
            if (i == this.i && i2 == v4bVar.w) {
                return true;
            }
            if (i == this.j && i2 == v4bVar.x) {
                return true;
            }
            if (i == this.k && i2 == v4bVar.y) {
                return true;
            }
            if (i == this.l && i2 == v4bVar.n) {
                return true;
            }
            if (i == this.m && i2 == v4bVar.E) {
                return true;
            }
            if (i == this.q && i2 == v4bVar.L) {
                return true;
            }
            if (i == this.r && i2 == v4bVar.M) {
                return true;
            }
            if (i == this.s && i2 == v4bVar.N) {
                return true;
            }
            if (i == this.t && i2 == v4bVar.O) {
                return true;
            }
            if (i == this.u && i2 == v4bVar.P) {
                return true;
            }
            if (i == this.v && i2 == v4bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == v4bVar.F) {
                return true;
            }
            if (i == this.o && i2 == v4bVar.G) {
                return true;
            }
            if (i == this.p && i2 == v4bVar.H) {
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
        v4b v4bVar = this.b;
        this.a = v4bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, v4bVar.d(i3));
        }
        this.e = v4bVar.e;
        this.f = v4bVar.h;
        this.g = v4bVar.r;
        this.h = v4bVar.s;
        this.i = v4bVar.w;
        this.j = v4bVar.x;
        this.k = v4bVar.y;
        this.l = v4bVar.n;
        this.m = v4bVar.E;
        this.w = v4bVar.J;
        this.x = v4bVar.K;
        this.n = v4bVar.F;
        this.o = v4bVar.G;
        this.p = v4bVar.H;
        this.q = v4bVar.L;
        this.r = v4bVar.M;
        this.s = v4bVar.N;
        this.t = v4bVar.O;
        this.u = v4bVar.P;
        this.v = v4bVar.Q;
        v4bVar.E();
        e76 e76Var = this.c;
        int K0 = e76Var.K0();
        int M0 = e76Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (v4bVar.c(K0) != -1 && (m = e76Var.m(K0)) != null) {
                    j = v4bVar.c(K0);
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
        g18.a(this, true).c(v4bVar);
        if (j != -1) {
            while (true) {
                if (i2 < v4bVar.d0) {
                    if (v4bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                e76Var.g1(i2, i);
            }
        }
    }
}
