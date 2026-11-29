package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class d4b extends eme {
    public int a;
    public final v3b b;
    public final v66 c;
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

    public d4b(v3b v3bVar, v66 v66Var) {
        this.b = v3bVar;
        this.c = v66Var;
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
        v3b v3bVar = this.b;
        if (i3 == 13 && v3bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && v3bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - v3bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == v3bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == v3bVar.h) {
                return true;
            }
            if (i == this.g && i2 == v3bVar.r) {
                return true;
            }
            if (i == this.h && i2 == v3bVar.s) {
                return true;
            }
            if (i == this.i && i2 == v3bVar.w) {
                return true;
            }
            if (i == this.j && i2 == v3bVar.x) {
                return true;
            }
            if (i == this.k && i2 == v3bVar.y) {
                return true;
            }
            if (i == this.l && i2 == v3bVar.n) {
                return true;
            }
            if (i == this.m && i2 == v3bVar.E) {
                return true;
            }
            if (i == this.q && i2 == v3bVar.L) {
                return true;
            }
            if (i == this.r && i2 == v3bVar.M) {
                return true;
            }
            if (i == this.s && i2 == v3bVar.N) {
                return true;
            }
            if (i == this.t && i2 == v3bVar.O) {
                return true;
            }
            if (i == this.u && i2 == v3bVar.P) {
                return true;
            }
            if (i == this.v && i2 == v3bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == v3bVar.F) {
                return true;
            }
            if (i == this.o && i2 == v3bVar.G) {
                return true;
            }
            if (i == this.p && i2 == v3bVar.H) {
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
        v3b v3bVar = this.b;
        this.a = v3bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, v3bVar.d(i3));
        }
        this.e = v3bVar.e;
        this.f = v3bVar.h;
        this.g = v3bVar.r;
        this.h = v3bVar.s;
        this.i = v3bVar.w;
        this.j = v3bVar.x;
        this.k = v3bVar.y;
        this.l = v3bVar.n;
        this.m = v3bVar.E;
        this.w = v3bVar.J;
        this.x = v3bVar.K;
        this.n = v3bVar.F;
        this.o = v3bVar.G;
        this.p = v3bVar.H;
        this.q = v3bVar.L;
        this.r = v3bVar.M;
        this.s = v3bVar.N;
        this.t = v3bVar.O;
        this.u = v3bVar.P;
        this.v = v3bVar.Q;
        v3bVar.E();
        v66 v66Var = this.c;
        int K0 = v66Var.K0();
        int M0 = v66Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (v3bVar.c(K0) != -1 && (m = v66Var.m(K0)) != null) {
                    j = v3bVar.c(K0);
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
        l08.a(this, true).c(v3bVar);
        if (j != -1) {
            while (true) {
                if (i2 < v3bVar.d0) {
                    if (v3bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                v66Var.g1(i2, i);
            }
        }
    }
}
