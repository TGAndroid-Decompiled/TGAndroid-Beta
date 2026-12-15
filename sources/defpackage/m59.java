package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class m59 extends bi0 {
    public final aa3 i;
    public final a88 j;
    public final pu3 k;
    public final cif l;
    public final int m;
    public final is4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public fdc t;
    public nz6 u;

    public m59(nz6 nz6Var, aa3 aa3Var, a88 a88Var, pu3 pu3Var, cif cifVar, int i, is4 is4Var) {
        this.u = nz6Var;
        this.i = aa3Var;
        this.j = a88Var;
        this.k = pu3Var;
        this.l = cifVar;
        this.m = i;
        this.n = is4Var;
    }

    @Override
    public final boolean a(nz6 nz6Var) {
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        iz6 iz6Var2 = nz6Var.b;
        if (iz6Var2 != null && iz6Var2.a.equals(iz6Var.a) && iz6Var2.h == iz6Var.h && Objects.equals(iz6Var2.f, iz6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final f07 c(c67 c67Var, y37 y37Var, long j) {
        ca3 createDataSource = this.i.createDataSource();
        fdc fdcVar = this.t;
        if (fdcVar != null) {
            createDataSource.addTransferListener(fdcVar);
        }
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        Uri uri = iz6Var.a;
        this.g.getClass();
        return new k59(uri, createDataSource, new y37((fb4) this.j.b, (byte) 11), this.k, new mu3(this.d.c, 0, c67Var), this.l, b(c67Var), this, y37Var, iz6Var.f, this.m, this.n, smc.T(iz6Var.h), null);
    }

    @Override
    public final synchronized nz6 i() {
        return this.u;
    }

    @Override
    public final void m(fdc fdcVar) {
        this.t = fdcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        fp8 fp8Var = this.g;
        fp8Var.getClass();
        pu3 pu3Var = this.k;
        pu3Var.n(myLooper, fp8Var);
        pu3Var.a();
        u();
    }

    @Override
    public final void o(f07 f07Var) {
        y1a[] y1aVarArr;
        k59 k59Var = (k59) f07Var;
        if (k59Var.P) {
            for (y1a y1aVar : k59Var.M) {
                y1aVar.l();
                ju3 ju3Var = y1aVar.h;
                if (ju3Var != null) {
                    ju3Var.c(y1aVar.e);
                    y1aVar.h = null;
                    y1aVar.g = null;
                }
            }
        }
        k59Var.y.d0(k59Var);
        k59Var.I.removeCallbacksAndMessages(null);
        k59Var.J = null;
        k59Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(nz6 nz6Var) {
        this.u = nz6Var;
    }

    public final void u() {
        hz6 hz6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        nz6 i = i();
        if (z2) {
            hz6Var = i.c;
        } else {
            hz6Var = null;
        }
        l2c awaVar = new awa(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, hz6Var);
        if (this.o) {
            awaVar = new zo6(awaVar, (byte) 1);
        }
        n(awaVar);
    }

    public final void v(long j, a8a a8aVar, boolean z) {
        if (!this.s || !a8aVar.e()) {
            this.s = !a8aVar.e();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean d = a8aVar.d();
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
