package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class ky8 extends rg0 {
    public final o73 i;
    public final t08 j;
    public final zr3 k;
    public final w9f l;
    public final int m;
    public final ip4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public m5c t;
    public ju6 u;

    public ky8(ju6 ju6Var, o73 o73Var, t08 t08Var, zr3 zr3Var, w9f w9fVar, int i, ip4 ip4Var) {
        this.u = ju6Var;
        this.i = o73Var;
        this.j = t08Var;
        this.k = zr3Var;
        this.l = w9fVar;
        this.m = i;
        this.n = ip4Var;
    }

    @Override
    public final boolean a(ju6 ju6Var) {
        eu6 eu6Var = i().b;
        eu6Var.getClass();
        eu6 eu6Var2 = ju6Var.b;
        if (eu6Var2 != null && eu6Var2.a.equals(eu6Var.a) && eu6Var2.h == eu6Var.h && Objects.equals(eu6Var2.f, eu6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final bv6 c(z07 z07Var, vy6 vy6Var, long j) {
        q73 createDataSource = this.i.createDataSource();
        m5c m5cVar = this.t;
        if (m5cVar != null) {
            createDataSource.addTransferListener(m5cVar);
        }
        eu6 eu6Var = i().b;
        eu6Var.getClass();
        Uri uri = eu6Var.a;
        this.g.getClass();
        return new iy8(uri, createDataSource, new vy6((q84) this.j.b, (byte) 11), this.k, new wr3(this.d.c, 0, z07Var), this.l, b(z07Var), this, vy6Var, eu6Var.f, this.m, this.n, xec.T(eu6Var.h), null);
    }

    @Override
    public final synchronized ju6 i() {
        return this.u;
    }

    @Override
    public final void m(m5c m5cVar) {
        this.t = m5cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        ki8 ki8Var = this.g;
        ki8Var.getClass();
        zr3 zr3Var = this.k;
        zr3Var.w(myLooper, ki8Var);
        zr3Var.a();
        u();
    }

    @Override
    public final void o(bv6 bv6Var) {
        hv9[] hv9VarArr;
        iy8 iy8Var = (iy8) bv6Var;
        if (iy8Var.P) {
            for (hv9 hv9Var : iy8Var.M) {
                hv9Var.l();
                tr3 tr3Var = hv9Var.h;
                if (tr3Var != null) {
                    tr3Var.c(hv9Var.e);
                    hv9Var.h = null;
                    hv9Var.g = null;
                }
            }
        }
        iy8Var.y.g0(iy8Var);
        iy8Var.I.removeCallbacksAndMessages(null);
        iy8Var.J = null;
        iy8Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(ju6 ju6Var) {
        this.u = ju6Var;
    }

    public final void u() {
        du6 du6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        ju6 i = i();
        if (z2) {
            du6Var = i.c;
        } else {
            du6Var = null;
        }
        qub soaVar = new soa(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, du6Var);
        if (this.o) {
            soaVar = new hj6(soaVar, (byte) 1);
        }
        n(soaVar);
    }

    public final void v(long j, k1a k1aVar, boolean z) {
        if (!this.s || !k1aVar.d()) {
            this.s = !k1aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = k1aVar.c();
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
