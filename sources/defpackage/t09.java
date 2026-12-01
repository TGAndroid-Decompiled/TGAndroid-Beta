package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class t09 extends ch0 {
    public final l83 i;
    public final a38 j;
    public final ws3 k;
    public final ncf l;
    public final int m;
    public final jq4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public v7c t;
    public iw6 u;

    public t09(iw6 iw6Var, l83 l83Var, a38 a38Var, ws3 ws3Var, ncf ncfVar, int i, jq4 jq4Var) {
        this.u = iw6Var;
        this.i = l83Var;
        this.j = a38Var;
        this.k = ws3Var;
        this.l = ncfVar;
        this.m = i;
        this.n = jq4Var;
    }

    @Override
    public final boolean a(iw6 iw6Var) {
        dw6 dw6Var = i().b;
        dw6Var.getClass();
        dw6 dw6Var2 = iw6Var.b;
        if (dw6Var2 != null && dw6Var2.a.equals(dw6Var.a) && dw6Var2.h == dw6Var.h && Objects.equals(dw6Var2.f, dw6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        n83 createDataSource = this.i.createDataSource();
        v7c v7cVar = this.t;
        if (v7cVar != null) {
            createDataSource.addTransferListener(v7cVar);
        }
        dw6 dw6Var = i().b;
        dw6Var.getClass();
        Uri uri = dw6Var.a;
        this.g.getClass();
        return new r09(uri, createDataSource, new u07((n94) this.j.b, (byte) 11), this.k, new ts3(this.d.c, 0, y27Var), this.l, b(y27Var), this, u07Var, dw6Var.f, this.m, this.n, ghc.T(dw6Var.h), null);
    }

    @Override
    public final synchronized iw6 i() {
        return this.u;
    }

    @Override
    public final void m(v7c v7cVar) {
        this.t = v7cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        uk8 uk8Var = this.g;
        uk8Var.getClass();
        ws3 ws3Var = this.k;
        ws3Var.w(myLooper, uk8Var);
        ws3Var.a();
        u();
    }

    @Override
    public final void o(bx6 bx6Var) {
        ox9[] ox9VarArr;
        r09 r09Var = (r09) bx6Var;
        if (r09Var.P) {
            for (ox9 ox9Var : r09Var.M) {
                ox9Var.l();
                qs3 qs3Var = ox9Var.h;
                if (qs3Var != null) {
                    qs3Var.c(ox9Var.e);
                    ox9Var.h = null;
                    ox9Var.g = null;
                }
            }
        }
        r09Var.y.g0(r09Var);
        r09Var.I.removeCallbacksAndMessages(null);
        r09Var.J = null;
        r09Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(iw6 iw6Var) {
        this.u = iw6Var;
    }

    public final void u() {
        cw6 cw6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        iw6 i = i();
        if (z2) {
            cw6Var = i.c;
        } else {
            cw6Var = null;
        }
        zwb craVar = new cra(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, cw6Var);
        if (this.o) {
            craVar = new il6(craVar, (byte) 1);
        }
        n(craVar);
    }

    public final void v(long j, q3a q3aVar, boolean z) {
        if (!this.s || !q3aVar.d()) {
            this.s = !q3aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = q3aVar.c();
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
