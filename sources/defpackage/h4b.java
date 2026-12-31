package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class h4b extends zth {
    public int a;
    public final a4b b;
    public final l86 c;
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

    public h4b(a4b a4bVar, l86 l86Var) {
        this.b = a4bVar;
        this.c = l86Var;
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
        a4b a4bVar = this.b;
        if (i3 == 13 && a4bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && a4bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - a4bVar.M) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == a4bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == a4bVar.h) {
                return true;
            }
            if (i == this.g && i2 == a4bVar.r) {
                return true;
            }
            if (i == this.h && i2 == a4bVar.s) {
                return true;
            }
            if (i == this.i && i2 == a4bVar.w) {
                return true;
            }
            if (i == this.j && i2 == a4bVar.x) {
                return true;
            }
            if (i == this.k && i2 == a4bVar.y) {
                return true;
            }
            if (i == this.l && i2 == a4bVar.n) {
                return true;
            }
            if (i == this.m && i2 == a4bVar.H) {
                return true;
            }
            if (i == this.q && i2 == a4bVar.O) {
                return true;
            }
            if (i == this.r && i2 == a4bVar.P) {
                return true;
            }
            if (i == this.s && i2 == a4bVar.Q) {
                return true;
            }
            if (i == this.t && i2 == a4bVar.R) {
                return true;
            }
            if (i == this.u && i2 == a4bVar.S) {
                return true;
            }
            if (i == this.v && i2 == a4bVar.T) {
                return true;
            }
            if (i == this.n && i2 == a4bVar.I) {
                return true;
            }
            if (i == this.o && i2 == a4bVar.J) {
                return true;
            }
            if (i == this.p && i2 == a4bVar.K) {
                return true;
            }
            return false;
        }
    }

    @Override
    public final int c() {
        return this.b.g0;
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
        a4b a4bVar = this.b;
        this.a = a4bVar.g0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, a4bVar.d(i3));
        }
        this.e = a4bVar.e;
        this.f = a4bVar.h;
        this.g = a4bVar.r;
        this.h = a4bVar.s;
        this.i = a4bVar.w;
        this.j = a4bVar.x;
        this.k = a4bVar.y;
        this.l = a4bVar.n;
        this.m = a4bVar.H;
        this.w = a4bVar.M;
        this.x = a4bVar.N;
        this.n = a4bVar.I;
        this.o = a4bVar.J;
        this.p = a4bVar.K;
        this.q = a4bVar.O;
        this.r = a4bVar.P;
        this.s = a4bVar.Q;
        this.t = a4bVar.R;
        this.u = a4bVar.S;
        this.v = a4bVar.T;
        a4bVar.E();
        l86 l86Var = this.c;
        int K0 = l86Var.K0();
        int M0 = l86Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (a4bVar.c(K0) != -1 && (m = l86Var.m(K0)) != null) {
                    j = a4bVar.c(K0);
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
        f48.a(this, true).c(a4bVar);
        if (j != -1) {
            while (true) {
                if (i2 < a4bVar.g0) {
                    if (a4bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                l86Var.g1(i2, i);
            }
        }
    }
}
