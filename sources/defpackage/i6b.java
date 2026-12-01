package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class i6b extends soe {
    public int a;
    public final a6b b;
    public final b86 c;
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

    public i6b(a6b a6bVar, b86 b86Var) {
        this.b = a6bVar;
        this.c = b86Var;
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
        a6b a6bVar = this.b;
        if (i3 == 13 && a6bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && a6bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - a6bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == a6bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == a6bVar.h) {
                return true;
            }
            if (i == this.g && i2 == a6bVar.r) {
                return true;
            }
            if (i == this.h && i2 == a6bVar.s) {
                return true;
            }
            if (i == this.i && i2 == a6bVar.w) {
                return true;
            }
            if (i == this.j && i2 == a6bVar.x) {
                return true;
            }
            if (i == this.k && i2 == a6bVar.y) {
                return true;
            }
            if (i == this.l && i2 == a6bVar.n) {
                return true;
            }
            if (i == this.m && i2 == a6bVar.E) {
                return true;
            }
            if (i == this.q && i2 == a6bVar.L) {
                return true;
            }
            if (i == this.r && i2 == a6bVar.M) {
                return true;
            }
            if (i == this.s && i2 == a6bVar.N) {
                return true;
            }
            if (i == this.t && i2 == a6bVar.O) {
                return true;
            }
            if (i == this.u && i2 == a6bVar.P) {
                return true;
            }
            if (i == this.v && i2 == a6bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == a6bVar.F) {
                return true;
            }
            if (i == this.o && i2 == a6bVar.G) {
                return true;
            }
            if (i == this.p && i2 == a6bVar.H) {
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
        a6b a6bVar = this.b;
        this.a = a6bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, a6bVar.d(i3));
        }
        this.e = a6bVar.e;
        this.f = a6bVar.h;
        this.g = a6bVar.r;
        this.h = a6bVar.s;
        this.i = a6bVar.w;
        this.j = a6bVar.x;
        this.k = a6bVar.y;
        this.l = a6bVar.n;
        this.m = a6bVar.E;
        this.w = a6bVar.J;
        this.x = a6bVar.K;
        this.n = a6bVar.F;
        this.o = a6bVar.G;
        this.p = a6bVar.H;
        this.q = a6bVar.L;
        this.r = a6bVar.M;
        this.s = a6bVar.N;
        this.t = a6bVar.O;
        this.u = a6bVar.P;
        this.v = a6bVar.Q;
        a6bVar.E();
        b86 b86Var = this.c;
        int K0 = b86Var.K0();
        int M0 = b86Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (a6bVar.c(K0) != -1 && (m = b86Var.m(K0)) != null) {
                    j = a6bVar.c(K0);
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
        k28.a(this, true).c(a6bVar);
        if (j != -1) {
            while (true) {
                if (i2 < a6bVar.d0) {
                    if (a6bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                b86Var.g1(i2, i);
            }
        }
    }
}
