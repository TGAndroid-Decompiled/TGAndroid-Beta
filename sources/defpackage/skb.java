package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class skb extends uqg {
    public int a;
    public final kkb b;
    public final xh6 c;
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

    public skb(kkb kkbVar, xh6 xh6Var) {
        this.b = kkbVar;
        this.c = xh6Var;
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
        kkb kkbVar = this.b;
        if (i3 == 13 && kkbVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && kkbVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - kkbVar.M) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == kkbVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == kkbVar.h) {
                return true;
            }
            if (i == this.g && i2 == kkbVar.r) {
                return true;
            }
            if (i == this.h && i2 == kkbVar.s) {
                return true;
            }
            if (i == this.i && i2 == kkbVar.w) {
                return true;
            }
            if (i == this.j && i2 == kkbVar.x) {
                return true;
            }
            if (i == this.k && i2 == kkbVar.y) {
                return true;
            }
            if (i == this.l && i2 == kkbVar.n) {
                return true;
            }
            if (i == this.m && i2 == kkbVar.H) {
                return true;
            }
            if (i == this.q && i2 == kkbVar.O) {
                return true;
            }
            if (i == this.r && i2 == kkbVar.P) {
                return true;
            }
            if (i == this.s && i2 == kkbVar.Q) {
                return true;
            }
            if (i == this.t && i2 == kkbVar.R) {
                return true;
            }
            if (i == this.u && i2 == kkbVar.S) {
                return true;
            }
            if (i == this.v && i2 == kkbVar.T) {
                return true;
            }
            if (i == this.n && i2 == kkbVar.I) {
                return true;
            }
            if (i == this.o && i2 == kkbVar.J) {
                return true;
            }
            if (i == this.p && i2 == kkbVar.K) {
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
        kkb kkbVar = this.b;
        this.a = kkbVar.g0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, kkbVar.d(i3));
        }
        this.e = kkbVar.e;
        this.f = kkbVar.h;
        this.g = kkbVar.r;
        this.h = kkbVar.s;
        this.i = kkbVar.w;
        this.j = kkbVar.x;
        this.k = kkbVar.y;
        this.l = kkbVar.n;
        this.m = kkbVar.H;
        this.w = kkbVar.M;
        this.x = kkbVar.N;
        this.n = kkbVar.I;
        this.o = kkbVar.J;
        this.p = kkbVar.K;
        this.q = kkbVar.O;
        this.r = kkbVar.P;
        this.s = kkbVar.Q;
        this.t = kkbVar.R;
        this.u = kkbVar.S;
        this.v = kkbVar.T;
        kkbVar.E();
        xh6 xh6Var = this.c;
        int K0 = xh6Var.K0();
        int M0 = xh6Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (kkbVar.c(K0) != -1 && (m = xh6Var.m(K0)) != null) {
                    j = kkbVar.c(K0);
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
        re8.a(this, true).c(kkbVar);
        if (j != -1) {
            while (true) {
                if (i2 < kkbVar.g0) {
                    if (kkbVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                xh6Var.g1(i2, i);
            }
        }
    }
}
