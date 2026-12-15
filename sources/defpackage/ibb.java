package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class ibb extends fue {
    public int a;
    public final abb b;
    public final qb6 c;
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

    public ibb(abb abbVar, qb6 qb6Var) {
        this.b = abbVar;
        this.c = qb6Var;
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
        abb abbVar = this.b;
        if (i3 == 13 && abbVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && abbVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - abbVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == abbVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == abbVar.h) {
                return true;
            }
            if (i == this.g && i2 == abbVar.r) {
                return true;
            }
            if (i == this.h && i2 == abbVar.s) {
                return true;
            }
            if (i == this.i && i2 == abbVar.w) {
                return true;
            }
            if (i == this.j && i2 == abbVar.x) {
                return true;
            }
            if (i == this.k && i2 == abbVar.y) {
                return true;
            }
            if (i == this.l && i2 == abbVar.n) {
                return true;
            }
            if (i == this.m && i2 == abbVar.E) {
                return true;
            }
            if (i == this.q && i2 == abbVar.L) {
                return true;
            }
            if (i == this.r && i2 == abbVar.M) {
                return true;
            }
            if (i == this.s && i2 == abbVar.N) {
                return true;
            }
            if (i == this.t && i2 == abbVar.O) {
                return true;
            }
            if (i == this.u && i2 == abbVar.P) {
                return true;
            }
            if (i == this.v && i2 == abbVar.Q) {
                return true;
            }
            if (i == this.n && i2 == abbVar.F) {
                return true;
            }
            if (i == this.o && i2 == abbVar.G) {
                return true;
            }
            if (i == this.p && i2 == abbVar.H) {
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
        abb abbVar = this.b;
        this.a = abbVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, abbVar.d(i3));
        }
        this.e = abbVar.e;
        this.f = abbVar.h;
        this.g = abbVar.r;
        this.h = abbVar.s;
        this.i = abbVar.w;
        this.j = abbVar.x;
        this.k = abbVar.y;
        this.l = abbVar.n;
        this.m = abbVar.E;
        this.w = abbVar.J;
        this.x = abbVar.K;
        this.n = abbVar.F;
        this.o = abbVar.G;
        this.p = abbVar.H;
        this.q = abbVar.L;
        this.r = abbVar.M;
        this.s = abbVar.N;
        this.t = abbVar.O;
        this.u = abbVar.P;
        this.v = abbVar.Q;
        abbVar.E();
        qb6 qb6Var = this.c;
        int K0 = qb6Var.K0();
        int M0 = qb6Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (abbVar.c(K0) != -1 && (m = qb6Var.m(K0)) != null) {
                    j = abbVar.c(K0);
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
        t68.a(this, true).c(abbVar);
        if (j != -1) {
            while (true) {
                if (i2 < abbVar.d0) {
                    if (abbVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                qb6Var.g1(i2, i);
            }
        }
    }
}
