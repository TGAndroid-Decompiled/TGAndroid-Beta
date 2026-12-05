package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class v29 extends qh0 {
    public final e93 i;
    public final r58 j;
    public final st3 k;
    public final fff l;
    public final int m;
    public final mr4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public hac t;
    public nx6 u;

    public v29(nx6 nx6Var, e93 e93Var, r58 r58Var, st3 st3Var, fff fffVar, int i, mr4 mr4Var) {
        this.u = nx6Var;
        this.i = e93Var;
        this.j = r58Var;
        this.k = st3Var;
        this.l = fffVar;
        this.m = i;
        this.n = mr4Var;
    }

    @Override
    public final boolean a(nx6 nx6Var) {
        ix6 ix6Var = i().b;
        ix6Var.getClass();
        ix6 ix6Var2 = nx6Var.b;
        if (ix6Var2 != null && ix6Var2.a.equals(ix6Var.a) && ix6Var2.h == ix6Var.h && Objects.equals(ix6Var2.f, ix6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final gy6 c(d47 d47Var, z17 z17Var, long j) {
        g93 createDataSource = this.i.createDataSource();
        hac hacVar = this.t;
        if (hacVar != null) {
            createDataSource.addTransferListener(hacVar);
        }
        ix6 ix6Var = i().b;
        ix6Var.getClass();
        Uri uri = ix6Var.a;
        this.g.getClass();
        return new t29(uri, createDataSource, new z17((ha4) this.j.b, (byte) 11), this.k, new pt3(this.d.c, 0, d47Var), this.l, b(d47Var), this, z17Var, ix6Var.f, this.m, this.n, wjc.T(ix6Var.h), null);
    }

    @Override
    public final synchronized nx6 i() {
        return this.u;
    }

    @Override
    public final void m(hac hacVar) {
        this.t = hacVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        vm8 vm8Var = this.g;
        vm8Var.getClass();
        st3 st3Var = this.k;
        st3Var.s(myLooper, vm8Var);
        st3Var.a();
        u();
    }

    @Override
    public final void o(gy6 gy6Var) {
        pz9[] pz9VarArr;
        t29 t29Var = (t29) gy6Var;
        if (t29Var.P) {
            for (pz9 pz9Var : t29Var.M) {
                pz9Var.l();
                mt3 mt3Var = pz9Var.h;
                if (mt3Var != null) {
                    mt3Var.c(pz9Var.e);
                    pz9Var.h = null;
                    pz9Var.g = null;
                }
            }
        }
        t29Var.y.h0(t29Var);
        t29Var.I.removeCallbacksAndMessages(null);
        t29Var.J = null;
        t29Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(nx6 nx6Var) {
        this.u = nx6Var;
    }

    public final void u() {
        hx6 hx6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        nx6 i = i();
        if (z2) {
            hx6Var = i.c;
        } else {
            hx6Var = null;
        }
        nzb itaVar = new ita(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, hx6Var);
        if (this.o) {
            itaVar = new om6(itaVar, (byte) 1);
        }
        n(itaVar);
    }

    public final void v(long j, s5a s5aVar, boolean z) {
        if (!this.s || !s5aVar.d()) {
            this.s = !s5aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = s5aVar.c();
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
