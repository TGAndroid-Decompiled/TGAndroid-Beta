package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class b7b extends rpe {
    public int a;
    public final t6b b;
    public final u86 c;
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

    public b7b(t6b t6bVar, u86 u86Var) {
        this.b = t6bVar;
        this.c = u86Var;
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
        t6b t6bVar = this.b;
        if (i3 == 13 && t6bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && t6bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - t6bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == t6bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == t6bVar.h) {
                return true;
            }
            if (i == this.g && i2 == t6bVar.r) {
                return true;
            }
            if (i == this.h && i2 == t6bVar.s) {
                return true;
            }
            if (i == this.i && i2 == t6bVar.w) {
                return true;
            }
            if (i == this.j && i2 == t6bVar.x) {
                return true;
            }
            if (i == this.k && i2 == t6bVar.y) {
                return true;
            }
            if (i == this.l && i2 == t6bVar.n) {
                return true;
            }
            if (i == this.m && i2 == t6bVar.E) {
                return true;
            }
            if (i == this.q && i2 == t6bVar.L) {
                return true;
            }
            if (i == this.r && i2 == t6bVar.M) {
                return true;
            }
            if (i == this.s && i2 == t6bVar.N) {
                return true;
            }
            if (i == this.t && i2 == t6bVar.O) {
                return true;
            }
            if (i == this.u && i2 == t6bVar.P) {
                return true;
            }
            if (i == this.v && i2 == t6bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == t6bVar.F) {
                return true;
            }
            if (i == this.o && i2 == t6bVar.G) {
                return true;
            }
            if (i == this.p && i2 == t6bVar.H) {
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
        t6b t6bVar = this.b;
        this.a = t6bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, t6bVar.d(i3));
        }
        this.e = t6bVar.e;
        this.f = t6bVar.h;
        this.g = t6bVar.r;
        this.h = t6bVar.s;
        this.i = t6bVar.w;
        this.j = t6bVar.x;
        this.k = t6bVar.y;
        this.l = t6bVar.n;
        this.m = t6bVar.E;
        this.w = t6bVar.J;
        this.x = t6bVar.K;
        this.n = t6bVar.F;
        this.o = t6bVar.G;
        this.p = t6bVar.H;
        this.q = t6bVar.L;
        this.r = t6bVar.M;
        this.s = t6bVar.N;
        this.t = t6bVar.O;
        this.u = t6bVar.P;
        this.v = t6bVar.Q;
        t6bVar.E();
        u86 u86Var = this.c;
        int K0 = u86Var.K0();
        int M0 = u86Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (t6bVar.c(K0) != -1 && (m = u86Var.m(K0)) != null) {
                    j = t6bVar.c(K0);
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
        a38.a(this, true).c(t6bVar);
        if (j != -1) {
            while (true) {
                if (i2 < t6bVar.d0) {
                    if (t6bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                u86Var.g1(i2, i);
            }
        }
    }
}
