package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class p49 extends ai0 {
    public final o93 i;
    public final p68 j;
    public final au3 k;
    public final egf l;
    public final int m;
    public final ur4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public hbc t;
    public yy6 u;

    public p49(yy6 yy6Var, o93 o93Var, p68 p68Var, au3 au3Var, egf egfVar, int i, ur4 ur4Var) {
        this.u = yy6Var;
        this.i = o93Var;
        this.j = p68Var;
        this.k = au3Var;
        this.l = egfVar;
        this.m = i;
        this.n = ur4Var;
    }

    @Override
    public final boolean a(yy6 yy6Var) {
        ty6 ty6Var = i().b;
        ty6Var.getClass();
        ty6 ty6Var2 = yy6Var.b;
        if (ty6Var2 != null && ty6Var2.a.equals(ty6Var.a) && ty6Var2.h == ty6Var.h && Objects.equals(ty6Var2.f, ty6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        q93 createDataSource = this.i.createDataSource();
        hbc hbcVar = this.t;
        if (hbcVar != null) {
            createDataSource.addTransferListener(hbcVar);
        }
        ty6 ty6Var = i().b;
        ty6Var.getClass();
        Uri uri = ty6Var.a;
        this.g.getClass();
        return new n49(uri, createDataSource, new j37((pa4) this.j.b, (byte) 11), this.k, new xt3(this.d.c, 0, n57Var), this.l, b(n57Var), this, j37Var, ty6Var.f, this.m, this.n, wkc.T(ty6Var.h), null);
    }

    @Override
    public final synchronized yy6 i() {
        return this.u;
    }

    @Override
    public final void m(hbc hbcVar) {
        this.t = hbcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        jo8 jo8Var = this.g;
        jo8Var.getClass();
        au3 au3Var = this.k;
        au3Var.h(myLooper, jo8Var);
        au3Var.a();
        u();
    }

    @Override
    public final void o(qz6 qz6Var) {
        v0a[] v0aVarArr;
        n49 n49Var = (n49) qz6Var;
        if (n49Var.P) {
            for (v0a v0aVar : n49Var.M) {
                v0aVar.l();
                ut3 ut3Var = v0aVar.h;
                if (ut3Var != null) {
                    ut3Var.c(v0aVar.e);
                    v0aVar.h = null;
                    v0aVar.g = null;
                }
            }
        }
        n49Var.y.h0(n49Var);
        n49Var.I.removeCallbacksAndMessages(null);
        n49Var.J = null;
        n49Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(yy6 yy6Var) {
        this.u = yy6Var;
    }

    public final void u() {
        sy6 sy6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        yy6 i = i();
        if (z2) {
            sy6Var = i.c;
        } else {
            sy6Var = null;
        }
        o0c suaVar = new sua(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, sy6Var);
        if (this.o) {
            suaVar = new zn6(suaVar, (byte) 1);
        }
        n(suaVar);
    }

    public final void v(long j, w6a w6aVar, boolean z) {
        if (!this.s || !w6aVar.d()) {
            this.s = !w6aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = w6aVar.c();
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
