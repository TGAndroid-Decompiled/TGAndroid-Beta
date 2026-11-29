package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class ty8 extends sh0 {
    public final n83 i;
    public final ez7 j;
    public final xs3 k;
    public final iaf l;
    public final int m;
    public final np4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public w5c t;
    public dv6 u;

    public ty8(dv6 dv6Var, n83 n83Var, ez7 ez7Var, xs3 xs3Var, iaf iafVar, int i, np4 np4Var) {
        this.u = dv6Var;
        this.i = n83Var;
        this.j = ez7Var;
        this.k = xs3Var;
        this.l = iafVar;
        this.m = i;
        this.n = np4Var;
    }

    @Override
    public final boolean a(dv6 dv6Var) {
        yu6 yu6Var = i().b;
        yu6Var.getClass();
        yu6 yu6Var2 = dv6Var.b;
        if (yu6Var2 != null && yu6Var2.a.equals(yu6Var.a) && yu6Var2.h == yu6Var.h && Objects.equals(yu6Var2.f, yu6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        p83 createDataSource = this.i.createDataSource();
        w5c w5cVar = this.t;
        if (w5cVar != null) {
            createDataSource.addTransferListener(w5cVar);
        }
        yu6 yu6Var = i().b;
        yu6Var.getClass();
        Uri uri = yu6Var.a;
        this.g.getClass();
        return new ry8(uri, createDataSource, new oz6((k94) this.j.b, (byte) 11), this.k, new us3(this.d.c, 0, s17Var), this.l, b(s17Var), this, oz6Var, yu6Var.f, this.m, this.n, ifc.T(yu6Var.h), null);
    }

    @Override
    public final synchronized dv6 i() {
        return this.u;
    }

    @Override
    public final void m(w5c w5cVar) {
        this.t = w5cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ti8 ti8Var = this.g;
        ti8Var.getClass();
        xs3 xs3Var = this.k;
        xs3Var.w(myLooper, ti8Var);
        xs3Var.a();
        u();
    }

    @Override
    public final void o(vv6 vv6Var) {
        rv9[] rv9VarArr;
        ry8 ry8Var = (ry8) vv6Var;
        if (ry8Var.P) {
            for (rv9 rv9Var : ry8Var.M) {
                rv9Var.l();
                rs3 rs3Var = rv9Var.h;
                if (rs3Var != null) {
                    rs3Var.c(rv9Var.e);
                    rv9Var.h = null;
                    rv9Var.g = null;
                }
            }
        }
        ry8Var.y.c0(ry8Var);
        ry8Var.I.removeCallbacksAndMessages(null);
        ry8Var.J = null;
        ry8Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(dv6 dv6Var) {
        this.u = dv6Var;
    }

    public final void u() {
        xu6 xu6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        dv6 i = i();
        if (z2) {
            xu6Var = i.c;
        } else {
            xu6Var = null;
        }
        cvb apaVar = new apa(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, xu6Var);
        if (this.o) {
            apaVar = new ck6(apaVar, (byte) 1);
        }
        n(apaVar);
    }

    public final void v(long j, s1a s1aVar, boolean z) {
        if (!this.s || !s1aVar.d()) {
            this.s = !s1aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = s1aVar.c();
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
