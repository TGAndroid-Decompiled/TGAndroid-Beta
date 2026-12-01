package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class f6b extends poe {
    public int a;
    public final x5b b;
    public final a86 c;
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

    public f6b(x5b x5bVar, a86 a86Var) {
        this.b = x5bVar;
        this.c = a86Var;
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
        x5b x5bVar = this.b;
        if (i3 == 13 && x5bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && x5bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - x5bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == x5bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == x5bVar.h) {
                return true;
            }
            if (i == this.g && i2 == x5bVar.r) {
                return true;
            }
            if (i == this.h && i2 == x5bVar.s) {
                return true;
            }
            if (i == this.i && i2 == x5bVar.w) {
                return true;
            }
            if (i == this.j && i2 == x5bVar.x) {
                return true;
            }
            if (i == this.k && i2 == x5bVar.y) {
                return true;
            }
            if (i == this.l && i2 == x5bVar.n) {
                return true;
            }
            if (i == this.m && i2 == x5bVar.E) {
                return true;
            }
            if (i == this.q && i2 == x5bVar.L) {
                return true;
            }
            if (i == this.r && i2 == x5bVar.M) {
                return true;
            }
            if (i == this.s && i2 == x5bVar.N) {
                return true;
            }
            if (i == this.t && i2 == x5bVar.O) {
                return true;
            }
            if (i == this.u && i2 == x5bVar.P) {
                return true;
            }
            if (i == this.v && i2 == x5bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == x5bVar.F) {
                return true;
            }
            if (i == this.o && i2 == x5bVar.G) {
                return true;
            }
            if (i == this.p && i2 == x5bVar.H) {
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
        x5b x5bVar = this.b;
        this.a = x5bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, x5bVar.d(i3));
        }
        this.e = x5bVar.e;
        this.f = x5bVar.h;
        this.g = x5bVar.r;
        this.h = x5bVar.s;
        this.i = x5bVar.w;
        this.j = x5bVar.x;
        this.k = x5bVar.y;
        this.l = x5bVar.n;
        this.m = x5bVar.E;
        this.w = x5bVar.J;
        this.x = x5bVar.K;
        this.n = x5bVar.F;
        this.o = x5bVar.G;
        this.p = x5bVar.H;
        this.q = x5bVar.L;
        this.r = x5bVar.M;
        this.s = x5bVar.N;
        this.t = x5bVar.O;
        this.u = x5bVar.P;
        this.v = x5bVar.Q;
        x5bVar.E();
        a86 a86Var = this.c;
        int K0 = a86Var.K0();
        int M0 = a86Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (x5bVar.c(K0) != -1 && (m = a86Var.m(K0)) != null) {
                    j = x5bVar.c(K0);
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
        h28.a(this, true).c(x5bVar);
        if (j != -1) {
            while (true) {
                if (i2 < x5bVar.d0) {
                    if (x5bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                a86Var.g1(i2, i);
            }
        }
    }
}
