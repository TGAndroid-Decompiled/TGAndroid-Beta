package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class n19 extends ph0 {
    public final e93 i;
    public final h48 j;
    public final qt3 k;
    public final qdf l;
    public final int m;
    public final cr4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public s8c t;
    public bx6 u;

    public n19(bx6 bx6Var, e93 e93Var, h48 h48Var, qt3 qt3Var, qdf qdfVar, int i, cr4 cr4Var) {
        this.u = bx6Var;
        this.i = e93Var;
        this.j = h48Var;
        this.k = qt3Var;
        this.l = qdfVar;
        this.m = i;
        this.n = cr4Var;
    }

    @Override
    public final boolean a(bx6 bx6Var) {
        ww6 ww6Var = i().b;
        ww6Var.getClass();
        ww6 ww6Var2 = bx6Var.b;
        if (ww6Var2 != null && ww6Var2.a.equals(ww6Var.a) && ww6Var2.h == ww6Var.h && Objects.equals(ww6Var2.f, ww6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        g93 createDataSource = this.i.createDataSource();
        s8c s8cVar = this.t;
        if (s8cVar != null) {
            createDataSource.addTransferListener(s8cVar);
        }
        ww6 ww6Var = i().b;
        ww6Var.getClass();
        Uri uri = ww6Var.a;
        this.g.getClass();
        return new l19(uri, createDataSource, new n17((ha4) this.j.b, (byte) 11), this.k, new nt3(this.d.c, 0, r37Var), this.l, b(r37Var), this, n17Var, ww6Var.f, this.m, this.n, gic.T(ww6Var.h), null);
    }

    @Override
    public final synchronized bx6 i() {
        return this.u;
    }

    @Override
    public final void m(s8c s8cVar) {
        this.t = s8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        qt3 qt3Var = this.k;
        qt3Var.s(myLooper, nl8Var);
        qt3Var.a();
        u();
    }

    @Override
    public final void o(tx6 tx6Var) {
        hy9[] hy9VarArr;
        l19 l19Var = (l19) tx6Var;
        if (l19Var.P) {
            for (hy9 hy9Var : l19Var.M) {
                hy9Var.l();
                kt3 kt3Var = hy9Var.h;
                if (kt3Var != null) {
                    kt3Var.c(hy9Var.e);
                    hy9Var.h = null;
                    hy9Var.g = null;
                }
            }
        }
        l19Var.y.h0(l19Var);
        l19Var.I.removeCallbacksAndMessages(null);
        l19Var.J = null;
        l19Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(bx6 bx6Var) {
        this.u = bx6Var;
    }

    public final void u() {
        vw6 vw6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        bx6 i = i();
        if (z2) {
            vw6Var = i.c;
        } else {
            vw6Var = null;
        }
        wxb vraVar = new vra(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, vw6Var);
        if (this.o) {
            vraVar = new cm6(vraVar, (byte) 1);
        }
        n(vraVar);
    }

    public final void v(long j, j4a j4aVar, boolean z) {
        if (!this.s || !j4aVar.d()) {
            this.s = !j4aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = j4aVar.c();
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
