package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class akb extends f6f {
    public int a;
    public final sjb b;
    public final bi6 c;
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

    public akb(sjb sjbVar, bi6 bi6Var) {
        this.b = sjbVar;
        this.c = bi6Var;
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
        sjb sjbVar = this.b;
        if (i3 == 13 && sjbVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && sjbVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - sjbVar.M) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == sjbVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == sjbVar.h) {
                return true;
            }
            if (i == this.g && i2 == sjbVar.r) {
                return true;
            }
            if (i == this.h && i2 == sjbVar.s) {
                return true;
            }
            if (i == this.i && i2 == sjbVar.w) {
                return true;
            }
            if (i == this.j && i2 == sjbVar.x) {
                return true;
            }
            if (i == this.k && i2 == sjbVar.y) {
                return true;
            }
            if (i == this.l && i2 == sjbVar.n) {
                return true;
            }
            if (i == this.m && i2 == sjbVar.H) {
                return true;
            }
            if (i == this.q && i2 == sjbVar.O) {
                return true;
            }
            if (i == this.r && i2 == sjbVar.P) {
                return true;
            }
            if (i == this.s && i2 == sjbVar.Q) {
                return true;
            }
            if (i == this.t && i2 == sjbVar.R) {
                return true;
            }
            if (i == this.u && i2 == sjbVar.S) {
                return true;
            }
            if (i == this.v && i2 == sjbVar.T) {
                return true;
            }
            if (i == this.n && i2 == sjbVar.I) {
                return true;
            }
            if (i == this.o && i2 == sjbVar.J) {
                return true;
            }
            if (i == this.p && i2 == sjbVar.K) {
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
        sjb sjbVar = this.b;
        this.a = sjbVar.g0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, sjbVar.d(i3));
        }
        this.e = sjbVar.e;
        this.f = sjbVar.h;
        this.g = sjbVar.r;
        this.h = sjbVar.s;
        this.i = sjbVar.w;
        this.j = sjbVar.x;
        this.k = sjbVar.y;
        this.l = sjbVar.n;
        this.m = sjbVar.H;
        this.w = sjbVar.M;
        this.x = sjbVar.N;
        this.n = sjbVar.I;
        this.o = sjbVar.J;
        this.p = sjbVar.K;
        this.q = sjbVar.O;
        this.r = sjbVar.P;
        this.s = sjbVar.Q;
        this.t = sjbVar.R;
        this.u = sjbVar.S;
        this.v = sjbVar.T;
        sjbVar.E();
        bi6 bi6Var = this.c;
        int K0 = bi6Var.K0();
        int M0 = bi6Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (sjbVar.c(K0) != -1 && (m = bi6Var.m(K0)) != null) {
                    j = sjbVar.c(K0);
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
        wd8.a(this, true).c(sjbVar);
        if (j != -1) {
            while (true) {
                if (i2 < sjbVar.g0) {
                    if (sjbVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                bi6Var.g1(i2, i);
            }
        }
    }
}
