package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class g19 extends li0 {
    public final r73 i;
    public final s09 j;
    public final pt3 k;
    public final rfi l;
    public final int m;
    public final qq4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public l9f t;
    public ww6 u;

    public g19(ww6 ww6Var, r73 r73Var, s09 s09Var, pt3 pt3Var, rfi rfiVar, int i, qq4 qq4Var) {
        this.u = ww6Var;
        this.i = r73Var;
        this.j = s09Var;
        this.k = pt3Var;
        this.l = rfiVar;
        this.m = i;
        this.n = qq4Var;
    }

    @Override
    public final boolean a(ww6 ww6Var) {
        sw6 sw6Var = i().b;
        sw6Var.getClass();
        sw6 sw6Var2 = ww6Var.b;
        if (sw6Var2 != null && sw6Var2.a.equals(sw6Var.a) && sw6Var2.h == sw6Var.h && Objects.equals(sw6Var2.f, sw6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final px6 c(k37 k37Var, oh2 oh2Var, long j) {
        t73 createDataSource = this.i.createDataSource();
        l9f l9fVar = this.t;
        if (l9fVar != null) {
            createDataSource.addTransferListener(l9fVar);
        }
        sw6 sw6Var = i().b;
        sw6Var.getClass();
        Uri uri = sw6Var.a;
        this.g.getClass();
        return new e19(uri, createDataSource, new f17((z94) this.j.b, (byte) 13), this.k, new mt3(this.d.c, 0, k37Var), this.l, b(k37Var), this, oh2Var, sw6Var.f, this.m, this.n, pjf.X(sw6Var.h), null);
    }

    @Override
    public final synchronized ww6 i() {
        return this.u;
    }

    @Override
    public final void m(l9f l9fVar) {
        this.t = l9fVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        sl8 sl8Var = this.g;
        sl8Var.getClass();
        pt3 pt3Var = this.k;
        pt3Var.r(myLooper, sl8Var);
        pt3Var.a();
        u();
    }

    @Override
    public final void o(px6 px6Var) {
        yw9[] yw9VarArr;
        e19 e19Var = (e19) px6Var;
        if (e19Var.S) {
            for (yw9 yw9Var : e19Var.P) {
                yw9Var.l();
                jt3 jt3Var = yw9Var.h;
                if (jt3Var != null) {
                    jt3Var.c(yw9Var.e);
                    yw9Var.h = null;
                    yw9Var.g = null;
                }
            }
        }
        e19Var.y.f0(e19Var);
        e19Var.L.removeCallbacksAndMessages(null);
        e19Var.M = null;
        e19Var.n0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(ww6 ww6Var) {
        this.u = ww6Var;
    }

    public final void u() {
        rw6 rw6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        ww6 i = i();
        if (z2) {
            rw6Var = i.c;
        } else {
            rw6Var = null;
        }
        zye npaVar = new npa(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, rw6Var);
        if (this.o) {
            npaVar = new em6(npaVar, (byte) 1);
        }
        n(npaVar);
    }

    public final void v(long j, a3a a3aVar, boolean z) {
        if (!this.s || !a3aVar.e()) {
            this.s = !a3aVar.e();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean d = a3aVar.d();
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
