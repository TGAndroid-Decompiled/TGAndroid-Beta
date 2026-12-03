package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class o19 extends qh0 {
    public final f93 i;
    public final i48 j;
    public final rt3 k;
    public final qdf l;
    public final int m;
    public final er4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public t8c t;
    public dx6 u;

    public o19(dx6 dx6Var, f93 f93Var, i48 i48Var, rt3 rt3Var, qdf qdfVar, int i, er4 er4Var) {
        this.u = dx6Var;
        this.i = f93Var;
        this.j = i48Var;
        this.k = rt3Var;
        this.l = qdfVar;
        this.m = i;
        this.n = er4Var;
    }

    @Override
    public final boolean a(dx6 dx6Var) {
        yw6 yw6Var = i().b;
        yw6Var.getClass();
        yw6 yw6Var2 = dx6Var.b;
        if (yw6Var2 != null && yw6Var2.a.equals(yw6Var.a) && yw6Var2.h == yw6Var.h && Objects.equals(yw6Var2.f, yw6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final vx6 c(t37 t37Var, p17 p17Var, long j) {
        h93 createDataSource = this.i.createDataSource();
        t8c t8cVar = this.t;
        if (t8cVar != null) {
            createDataSource.addTransferListener(t8cVar);
        }
        yw6 yw6Var = i().b;
        yw6Var.getClass();
        Uri uri = yw6Var.a;
        this.g.getClass();
        return new m19(uri, createDataSource, new p17((ia4) this.j.b, (byte) 11), this.k, new ot3(this.d.c, 0, t37Var), this.l, b(t37Var), this, p17Var, yw6Var.f, this.m, this.n, hic.T(yw6Var.h), null);
    }

    @Override
    public final synchronized dx6 i() {
        return this.u;
    }

    @Override
    public final void m(t8c t8cVar) {
        this.t = t8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        rt3 rt3Var = this.k;
        rt3Var.s(myLooper, ol8Var);
        rt3Var.a();
        u();
    }

    @Override
    public final void o(vx6 vx6Var) {
        iy9[] iy9VarArr;
        m19 m19Var = (m19) vx6Var;
        if (m19Var.P) {
            for (iy9 iy9Var : m19Var.M) {
                iy9Var.l();
                lt3 lt3Var = iy9Var.h;
                if (lt3Var != null) {
                    lt3Var.c(iy9Var.e);
                    iy9Var.h = null;
                    iy9Var.g = null;
                }
            }
        }
        m19Var.y.h0(m19Var);
        m19Var.I.removeCallbacksAndMessages(null);
        m19Var.J = null;
        m19Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(dx6 dx6Var) {
        this.u = dx6Var;
    }

    public final void u() {
        xw6 xw6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        dx6 i = i();
        if (z2) {
            xw6Var = i.c;
        } else {
            xw6Var = null;
        }
        wxb wraVar = new wra(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, xw6Var);
        if (this.o) {
            wraVar = new em6(wraVar, (byte) 1);
        }
        n(wraVar);
    }

    public final void v(long j, k4a k4aVar, boolean z) {
        if (!this.s || !k4aVar.d()) {
            this.s = !k4aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = k4aVar.c();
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
