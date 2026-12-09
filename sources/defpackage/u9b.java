package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class u9b extends fse {
    public int a;
    public final m9b b;
    public final ra6 c;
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

    public u9b(m9b m9bVar, ra6 ra6Var) {
        this.b = m9bVar;
        this.c = ra6Var;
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
        m9b m9bVar = this.b;
        if (i3 == 13 && m9bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && m9bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - m9bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == m9bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == m9bVar.h) {
                return true;
            }
            if (i == this.g && i2 == m9bVar.r) {
                return true;
            }
            if (i == this.h && i2 == m9bVar.s) {
                return true;
            }
            if (i == this.i && i2 == m9bVar.w) {
                return true;
            }
            if (i == this.j && i2 == m9bVar.x) {
                return true;
            }
            if (i == this.k && i2 == m9bVar.y) {
                return true;
            }
            if (i == this.l && i2 == m9bVar.n) {
                return true;
            }
            if (i == this.m && i2 == m9bVar.E) {
                return true;
            }
            if (i == this.q && i2 == m9bVar.L) {
                return true;
            }
            if (i == this.r && i2 == m9bVar.M) {
                return true;
            }
            if (i == this.s && i2 == m9bVar.N) {
                return true;
            }
            if (i == this.t && i2 == m9bVar.O) {
                return true;
            }
            if (i == this.u && i2 == m9bVar.P) {
                return true;
            }
            if (i == this.v && i2 == m9bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == m9bVar.F) {
                return true;
            }
            if (i == this.o && i2 == m9bVar.G) {
                return true;
            }
            if (i == this.p && i2 == m9bVar.H) {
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
        m9b m9bVar = this.b;
        this.a = m9bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, m9bVar.d(i3));
        }
        this.e = m9bVar.e;
        this.f = m9bVar.h;
        this.g = m9bVar.r;
        this.h = m9bVar.s;
        this.i = m9bVar.w;
        this.j = m9bVar.x;
        this.k = m9bVar.y;
        this.l = m9bVar.n;
        this.m = m9bVar.E;
        this.w = m9bVar.J;
        this.x = m9bVar.K;
        this.n = m9bVar.F;
        this.o = m9bVar.G;
        this.p = m9bVar.H;
        this.q = m9bVar.L;
        this.r = m9bVar.M;
        this.s = m9bVar.N;
        this.t = m9bVar.O;
        this.u = m9bVar.P;
        this.v = m9bVar.Q;
        m9bVar.E();
        ra6 ra6Var = this.c;
        int K0 = ra6Var.K0();
        int M0 = ra6Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (m9bVar.c(K0) != -1 && (m = ra6Var.m(K0)) != null) {
                    j = m9bVar.c(K0);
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
        x58.a(this, true).c(m9bVar);
        if (j != -1) {
            while (true) {
                if (i2 < m9bVar.d0) {
                    if (m9bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                ra6Var.g1(i2, i);
            }
        }
    }
}
