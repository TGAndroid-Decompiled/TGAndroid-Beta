package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class tz8 extends rg0 {
    public final r73 i;
    public final o28 j;
    public final cs3 k;
    public final obf l;
    public final int m;
    public final np4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public t6c t;
    public lv6 u;

    public tz8(lv6 lv6Var, r73 r73Var, o28 o28Var, cs3 cs3Var, obf obfVar, int i, np4 np4Var) {
        this.u = lv6Var;
        this.i = r73Var;
        this.j = o28Var;
        this.k = cs3Var;
        this.l = obfVar;
        this.m = i;
        this.n = np4Var;
    }

    @Override
    public final boolean a(lv6 lv6Var) {
        gv6 gv6Var = i().b;
        gv6Var.getClass();
        gv6 gv6Var2 = lv6Var.b;
        if (gv6Var2 != null && gv6Var2.a.equals(gv6Var.a) && gv6Var2.h == gv6Var.h && Objects.equals(gv6Var2.f, gv6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final ew6 c(a27 a27Var, wz6 wz6Var, long j) {
        t73 createDataSource = this.i.createDataSource();
        t6c t6cVar = this.t;
        if (t6cVar != null) {
            createDataSource.addTransferListener(t6cVar);
        }
        gv6 gv6Var = i().b;
        gv6Var.getClass();
        Uri uri = gv6Var.a;
        this.g.getClass();
        return new rz8(uri, createDataSource, new wz6((s84) this.j.b, (byte) 11), this.k, new zr3(this.d.c, 0, a27Var), this.l, b(a27Var), this, wz6Var, gv6Var.f, this.m, this.n, egc.T(gv6Var.h), null);
    }

    @Override
    public final synchronized lv6 i() {
        return this.u;
    }

    @Override
    public final void m(t6c t6cVar) {
        this.t = t6cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        sj8 sj8Var = this.g;
        sj8Var.getClass();
        cs3 cs3Var = this.k;
        cs3Var.s(myLooper, sj8Var);
        cs3Var.a();
        u();
    }

    @Override
    public final void o(ew6 ew6Var) {
        pw9[] pw9VarArr;
        rz8 rz8Var = (rz8) ew6Var;
        if (rz8Var.P) {
            for (pw9 pw9Var : rz8Var.M) {
                pw9Var.l();
                wr3 wr3Var = pw9Var.h;
                if (wr3Var != null) {
                    wr3Var.c(pw9Var.e);
                    pw9Var.h = null;
                    pw9Var.g = null;
                }
            }
        }
        rz8Var.y.c0(rz8Var);
        rz8Var.I.removeCallbacksAndMessages(null);
        rz8Var.J = null;
        rz8Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(lv6 lv6Var) {
        this.u = lv6Var;
    }

    public final void u() {
        fv6 fv6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        lv6 i = i();
        if (z2) {
            fv6Var = i.c;
        } else {
            fv6Var = null;
        }
        xvb zpaVar = new zpa(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, fv6Var);
        if (this.o) {
            zpaVar = new lk6(zpaVar, (byte) 1);
        }
        n(zpaVar);
    }

    public final void v(long j, r2a r2aVar, boolean z) {
        if (!this.s || !r2aVar.d()) {
            this.s = !r2aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = r2aVar.c();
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
