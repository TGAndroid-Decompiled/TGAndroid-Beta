package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class cbb extends rte {
    public int a;
    public final uab b;
    public final lb6 c;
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

    public cbb(uab uabVar, lb6 lb6Var) {
        this.b = uabVar;
        this.c = lb6Var;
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
        uab uabVar = this.b;
        if (i3 == 13 && uabVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && uabVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - uabVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == uabVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == uabVar.h) {
                return true;
            }
            if (i == this.g && i2 == uabVar.r) {
                return true;
            }
            if (i == this.h && i2 == uabVar.s) {
                return true;
            }
            if (i == this.i && i2 == uabVar.w) {
                return true;
            }
            if (i == this.j && i2 == uabVar.x) {
                return true;
            }
            if (i == this.k && i2 == uabVar.y) {
                return true;
            }
            if (i == this.l && i2 == uabVar.n) {
                return true;
            }
            if (i == this.m && i2 == uabVar.E) {
                return true;
            }
            if (i == this.q && i2 == uabVar.L) {
                return true;
            }
            if (i == this.r && i2 == uabVar.M) {
                return true;
            }
            if (i == this.s && i2 == uabVar.N) {
                return true;
            }
            if (i == this.t && i2 == uabVar.O) {
                return true;
            }
            if (i == this.u && i2 == uabVar.P) {
                return true;
            }
            if (i == this.v && i2 == uabVar.Q) {
                return true;
            }
            if (i == this.n && i2 == uabVar.F) {
                return true;
            }
            if (i == this.o && i2 == uabVar.G) {
                return true;
            }
            if (i == this.p && i2 == uabVar.H) {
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
        uab uabVar = this.b;
        this.a = uabVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, uabVar.d(i3));
        }
        this.e = uabVar.e;
        this.f = uabVar.h;
        this.g = uabVar.r;
        this.h = uabVar.s;
        this.i = uabVar.w;
        this.j = uabVar.x;
        this.k = uabVar.y;
        this.l = uabVar.n;
        this.m = uabVar.E;
        this.w = uabVar.J;
        this.x = uabVar.K;
        this.n = uabVar.F;
        this.o = uabVar.G;
        this.p = uabVar.H;
        this.q = uabVar.L;
        this.r = uabVar.M;
        this.s = uabVar.N;
        this.t = uabVar.O;
        this.u = uabVar.P;
        this.v = uabVar.Q;
        uabVar.E();
        lb6 lb6Var = this.c;
        int K0 = lb6Var.K0();
        int M0 = lb6Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (uabVar.c(K0) != -1 && (m = lb6Var.m(K0)) != null) {
                    j = uabVar.c(K0);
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
        n68.a(this, true).c(uabVar);
        if (j != -1) {
            while (true) {
                if (i2 < uabVar.d0) {
                    if (uabVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                lb6Var.g1(i2, i);
            }
        }
    }
}
