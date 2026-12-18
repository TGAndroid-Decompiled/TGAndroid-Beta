package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class ec9 extends ni0 {
    public final gb3 i;
    public final td8 j;
    public final dx3 k;
    public final ewe l;
    public final int m;
    public final ew4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public olc t;
    public g57 u;

    public ec9(g57 g57Var, gb3 gb3Var, td8 td8Var, dx3 dx3Var, ewe eweVar, int i, ew4 ew4Var) {
        this.u = g57Var;
        this.i = gb3Var;
        this.j = td8Var;
        this.k = dx3Var;
        this.l = eweVar;
        this.m = i;
        this.n = ew4Var;
    }

    @Override
    public final boolean a(g57 g57Var) {
        b57 b57Var = i().b;
        b57Var.getClass();
        b57 b57Var2 = g57Var.b;
        if (b57Var2 != null && b57Var2.a.equals(b57Var.a) && b57Var2.h == b57Var.h && Objects.equals(b57Var2.f, b57Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        ib3 createDataSource = this.i.createDataSource();
        olc olcVar = this.t;
        if (olcVar != null) {
            createDataSource.addTransferListener(olcVar);
        }
        b57 b57Var = i().b;
        b57Var.getClass();
        Uri uri = b57Var.a;
        this.g.getClass();
        return new cc9(uri, createDataSource, new p97((se4) this.j.b, (byte) 11), this.k, new ax3(this.d.c, 0, sb7Var), this.l, b(sb7Var), this, re3Var, b57Var.f, this.m, this.n, ovc.X(b57Var.h), null);
    }

    @Override
    public final synchronized g57 i() {
        return this.u;
    }

    @Override
    public final void m(olc olcVar) {
        this.t = olcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        wv8 wv8Var = this.g;
        wv8Var.getClass();
        dx3 dx3Var = this.k;
        dx3Var.i0(myLooper, wv8Var);
        dx3Var.d();
        u();
    }

    @Override
    public final void o(x57 x57Var) {
        m9a[] m9aVarArr;
        cc9 cc9Var = (cc9) x57Var;
        if (cc9Var.S) {
            for (m9a m9aVar : cc9Var.P) {
                m9aVar.l();
                xw3 xw3Var = m9aVar.h;
                if (xw3Var != null) {
                    xw3Var.c(m9aVar.e);
                    m9aVar.h = null;
                    m9aVar.g = null;
                }
            }
        }
        cc9Var.y.i0(cc9Var);
        cc9Var.L.removeCallbacksAndMessages(null);
        cc9Var.M = null;
        cc9Var.n0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(g57 g57Var) {
        this.u = g57Var;
    }

    public final void u() {
        a57 a57Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        g57 i = i();
        if (z2) {
            a57Var = i.c;
        } else {
            a57Var = null;
        }
        uac w3bVar = new w3b(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, a57Var);
        if (this.o) {
            w3bVar = new fu6(w3bVar, (byte) 1);
        }
        n(w3bVar);
    }

    public final void v(long j, sfa sfaVar, boolean z) {
        if (!this.s || !sfaVar.e()) {
            this.s = !sfaVar.e();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = sfaVar.c();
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
