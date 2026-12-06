package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class e39 extends uh0 {
    public final j93 i;
    public final z58 j;
    public final wt3 k;
    public final lff l;
    public final int m;
    public final or4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public nac t;
    public tx6 u;

    public e39(tx6 tx6Var, j93 j93Var, z58 z58Var, wt3 wt3Var, lff lffVar, int i, or4 or4Var) {
        this.u = tx6Var;
        this.i = j93Var;
        this.j = z58Var;
        this.k = wt3Var;
        this.l = lffVar;
        this.m = i;
        this.n = or4Var;
    }

    @Override
    public final boolean a(tx6 tx6Var) {
        ox6 ox6Var = i().b;
        ox6Var.getClass();
        ox6 ox6Var2 = tx6Var.b;
        if (ox6Var2 != null && ox6Var2.a.equals(ox6Var.a) && ox6Var2.h == ox6Var.h && Objects.equals(ox6Var2.f, ox6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final ly6 c(j47 j47Var, f27 f27Var, long j) {
        l93 createDataSource = this.i.createDataSource();
        nac nacVar = this.t;
        if (nacVar != null) {
            createDataSource.addTransferListener(nacVar);
        }
        ox6 ox6Var = i().b;
        ox6Var.getClass();
        Uri uri = ox6Var.a;
        this.g.getClass();
        return new c39(uri, createDataSource, new f27((la4) this.j.b, (byte) 11), this.k, new tt3(this.d.c, 0, j47Var), this.l, b(j47Var), this, f27Var, ox6Var.f, this.m, this.n, dkc.T(ox6Var.h), null);
    }

    @Override
    public final synchronized tx6 i() {
        return this.u;
    }

    @Override
    public final void m(nac nacVar) {
        this.t = nacVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        cn8 cn8Var = this.g;
        cn8Var.getClass();
        wt3 wt3Var = this.k;
        wt3Var.r(myLooper, cn8Var);
        wt3Var.a();
        u();
    }

    @Override
    public final void o(ly6 ly6Var) {
        a0a[] a0aVarArr;
        c39 c39Var = (c39) ly6Var;
        if (c39Var.P) {
            for (a0a a0aVar : c39Var.M) {
                a0aVar.l();
                qt3 qt3Var = a0aVar.h;
                if (qt3Var != null) {
                    qt3Var.c(a0aVar.e);
                    a0aVar.h = null;
                    a0aVar.g = null;
                }
            }
        }
        c39Var.y.f0(c39Var);
        c39Var.I.removeCallbacksAndMessages(null);
        c39Var.J = null;
        c39Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(tx6 tx6Var) {
        this.u = tx6Var;
    }

    public final void u() {
        nx6 nx6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        tx6 i = i();
        if (z2) {
            nx6Var = i.c;
        } else {
            nx6Var = null;
        }
        uzb vtaVar = new vta(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, nx6Var);
        if (this.o) {
            vtaVar = new tm6(vtaVar, (byte) 1);
        }
        n(vtaVar);
    }

    public final void v(long j, c6a c6aVar, boolean z) {
        if (!this.s || !c6aVar.d()) {
            this.s = !c6aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = c6aVar.c();
            if (!this.o && this.p == j && this.q == c && this.r == z) {
                return;
            }
            this.p = j;
            this.q = c;
            this.r = z;
            this.o = false;
            u();
        }
    }
}
