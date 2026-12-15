package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class fbb extends bue {
    public int a;
    public final xab b;
    public final nb6 c;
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

    public fbb(xab xabVar, nb6 nb6Var) {
        this.b = xabVar;
        this.c = nb6Var;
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
        xab xabVar = this.b;
        if (i3 == 13 && xabVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && xabVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - xabVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == xabVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == xabVar.h) {
                return true;
            }
            if (i == this.g && i2 == xabVar.r) {
                return true;
            }
            if (i == this.h && i2 == xabVar.s) {
                return true;
            }
            if (i == this.i && i2 == xabVar.w) {
                return true;
            }
            if (i == this.j && i2 == xabVar.x) {
                return true;
            }
            if (i == this.k && i2 == xabVar.y) {
                return true;
            }
            if (i == this.l && i2 == xabVar.n) {
                return true;
            }
            if (i == this.m && i2 == xabVar.E) {
                return true;
            }
            if (i == this.q && i2 == xabVar.L) {
                return true;
            }
            if (i == this.r && i2 == xabVar.M) {
                return true;
            }
            if (i == this.s && i2 == xabVar.N) {
                return true;
            }
            if (i == this.t && i2 == xabVar.O) {
                return true;
            }
            if (i == this.u && i2 == xabVar.P) {
                return true;
            }
            if (i == this.v && i2 == xabVar.Q) {
                return true;
            }
            if (i == this.n && i2 == xabVar.F) {
                return true;
            }
            if (i == this.o && i2 == xabVar.G) {
                return true;
            }
            if (i == this.p && i2 == xabVar.H) {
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
        xab xabVar = this.b;
        this.a = xabVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, xabVar.d(i3));
        }
        this.e = xabVar.e;
        this.f = xabVar.h;
        this.g = xabVar.r;
        this.h = xabVar.s;
        this.i = xabVar.w;
        this.j = xabVar.x;
        this.k = xabVar.y;
        this.l = xabVar.n;
        this.m = xabVar.E;
        this.w = xabVar.J;
        this.x = xabVar.K;
        this.n = xabVar.F;
        this.o = xabVar.G;
        this.p = xabVar.H;
        this.q = xabVar.L;
        this.r = xabVar.M;
        this.s = xabVar.N;
        this.t = xabVar.O;
        this.u = xabVar.P;
        this.v = xabVar.Q;
        xabVar.E();
        nb6 nb6Var = this.c;
        int K0 = nb6Var.K0();
        int M0 = nb6Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (xabVar.c(K0) != -1 && (m = nb6Var.m(K0)) != null) {
                    j = xabVar.c(K0);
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
        q68.a(this, true).c(xabVar);
        if (j != -1) {
            while (true) {
                if (i2 < xabVar.d0) {
                    if (xabVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                nb6Var.g1(i2, i);
            }
        }
    }
}
