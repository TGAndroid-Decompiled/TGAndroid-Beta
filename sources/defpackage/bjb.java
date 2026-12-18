package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class bjb extends x4f {
    public int a;
    public final tib b;
    public final ug6 c;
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

    public bjb(tib tibVar, ug6 ug6Var) {
        this.b = tibVar;
        this.c = ug6Var;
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
        tib tibVar = this.b;
        if (i3 == 13 && tibVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && tibVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - tibVar.M) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == tibVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == tibVar.h) {
                return true;
            }
            if (i == this.g && i2 == tibVar.r) {
                return true;
            }
            if (i == this.h && i2 == tibVar.s) {
                return true;
            }
            if (i == this.i && i2 == tibVar.w) {
                return true;
            }
            if (i == this.j && i2 == tibVar.x) {
                return true;
            }
            if (i == this.k && i2 == tibVar.y) {
                return true;
            }
            if (i == this.l && i2 == tibVar.n) {
                return true;
            }
            if (i == this.m && i2 == tibVar.H) {
                return true;
            }
            if (i == this.q && i2 == tibVar.O) {
                return true;
            }
            if (i == this.r && i2 == tibVar.P) {
                return true;
            }
            if (i == this.s && i2 == tibVar.Q) {
                return true;
            }
            if (i == this.t && i2 == tibVar.R) {
                return true;
            }
            if (i == this.u && i2 == tibVar.S) {
                return true;
            }
            if (i == this.v && i2 == tibVar.T) {
                return true;
            }
            if (i == this.n && i2 == tibVar.I) {
                return true;
            }
            if (i == this.o && i2 == tibVar.J) {
                return true;
            }
            if (i == this.p && i2 == tibVar.K) {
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
        tib tibVar = this.b;
        this.a = tibVar.g0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, tibVar.d(i3));
        }
        this.e = tibVar.e;
        this.f = tibVar.h;
        this.g = tibVar.r;
        this.h = tibVar.s;
        this.i = tibVar.w;
        this.j = tibVar.x;
        this.k = tibVar.y;
        this.l = tibVar.n;
        this.m = tibVar.H;
        this.w = tibVar.M;
        this.x = tibVar.N;
        this.n = tibVar.I;
        this.o = tibVar.J;
        this.p = tibVar.K;
        this.q = tibVar.O;
        this.r = tibVar.P;
        this.s = tibVar.Q;
        this.t = tibVar.R;
        this.u = tibVar.S;
        this.v = tibVar.T;
        tibVar.E();
        ug6 ug6Var = this.c;
        int K0 = ug6Var.K0();
        int M0 = ug6Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (tibVar.c(K0) != -1 && (m = ug6Var.m(K0)) != null) {
                    j = tibVar.c(K0);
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
        h18.a(this, true).c(tibVar);
        if (j != -1) {
            while (true) {
                if (i2 < tibVar.g0) {
                    if (tibVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                ug6Var.g1(i2, i);
            }
        }
    }
}
