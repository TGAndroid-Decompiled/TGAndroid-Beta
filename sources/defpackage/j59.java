package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class j59 extends bi0 {
    public final aa3 i;
    public final x78 j;
    public final ou3 k;
    public final yhf l;
    public final int m;
    public final hs4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public bdc t;
    public kz6 u;

    public j59(kz6 kz6Var, aa3 aa3Var, x78 x78Var, ou3 ou3Var, yhf yhfVar, int i, hs4 hs4Var) {
        this.u = kz6Var;
        this.i = aa3Var;
        this.j = x78Var;
        this.k = ou3Var;
        this.l = yhfVar;
        this.m = i;
        this.n = hs4Var;
    }

    @Override
    public final boolean a(kz6 kz6Var) {
        fz6 fz6Var = i().b;
        fz6Var.getClass();
        fz6 fz6Var2 = kz6Var.b;
        if (fz6Var2 != null && fz6Var2.a.equals(fz6Var.a) && fz6Var2.h == fz6Var.h && Objects.equals(fz6Var2.f, fz6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final c07 c(z57 z57Var, v37 v37Var, long j) {
        ca3 createDataSource = this.i.createDataSource();
        bdc bdcVar = this.t;
        if (bdcVar != null) {
            createDataSource.addTransferListener(bdcVar);
        }
        fz6 fz6Var = i().b;
        fz6Var.getClass();
        Uri uri = fz6Var.a;
        this.g.getClass();
        return new h59(uri, createDataSource, new v37((eb4) this.j.b, (byte) 11), this.k, new lu3(this.d.c, 0, z57Var), this.l, b(z57Var), this, v37Var, fz6Var.f, this.m, this.n, nmc.T(fz6Var.h), null);
    }

    @Override
    public final synchronized kz6 i() {
        return this.u;
    }

    @Override
    public final void m(bdc bdcVar) {
        this.t = bdcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        cp8 cp8Var = this.g;
        cp8Var.getClass();
        ou3 ou3Var = this.k;
        ou3Var.n(myLooper, cp8Var);
        ou3Var.a();
        u();
    }

    @Override
    public final void o(c07 c07Var) {
        v1a[] v1aVarArr;
        h59 h59Var = (h59) c07Var;
        if (h59Var.P) {
            for (v1a v1aVar : h59Var.M) {
                v1aVar.l();
                iu3 iu3Var = v1aVar.h;
                if (iu3Var != null) {
                    iu3Var.c(v1aVar.e);
                    v1aVar.h = null;
                    v1aVar.g = null;
                }
            }
        }
        h59Var.y.d0(h59Var);
        h59Var.I.removeCallbacksAndMessages(null);
        h59Var.J = null;
        h59Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(kz6 kz6Var) {
        this.u = kz6Var;
    }

    public final void u() {
        ez6 ez6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        kz6 i = i();
        if (z2) {
            ez6Var = i.c;
        } else {
            ez6Var = null;
        }
        h2c xvaVar = new xva(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, ez6Var);
        if (this.o) {
            xvaVar = new wo6(xvaVar, (byte) 1);
        }
        n(xvaVar);
    }

    public final void v(long j, x7a x7aVar, boolean z) {
        if (!this.s || !x7aVar.e()) {
            this.s = !x7aVar.e();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean d = x7aVar.d();
            if (!this.o && this.p == j && this.q == d && this.r == z) {
                return;
            }
            this.p = j;
            this.q = d;
            this.r = z;
            this.o = false;
            u();
        }
    }
}
