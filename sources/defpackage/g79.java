package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class g79 extends bi0 {
    public final v93 i;
    public final e78 j;
    public final qu3 k;
    public final klf l;
    public final int m;
    public final is4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public ufc t;
    public p07 u;

    public g79(p07 p07Var, v93 v93Var, e78 e78Var, qu3 qu3Var, klf klfVar, int i, is4 is4Var) {
        this.u = p07Var;
        this.i = v93Var;
        this.j = e78Var;
        this.k = qu3Var;
        this.l = klfVar;
        this.m = i;
        this.n = is4Var;
    }

    @Override
    public final boolean a(p07 p07Var) {
        k07 k07Var = i().b;
        k07Var.getClass();
        k07 k07Var2 = p07Var.b;
        if (k07Var2 != null && k07Var2.a.equals(k07Var.a) && k07Var2.h == k07Var.h && Objects.equals(k07Var2.f, k07Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        x93 createDataSource = this.i.createDataSource();
        ufc ufcVar = this.t;
        if (ufcVar != null) {
            createDataSource.addTransferListener(ufcVar);
        }
        k07 k07Var = i().b;
        k07Var.getClass();
        Uri uri = k07Var.a;
        this.g.getClass();
        return new e79(uri, createDataSource, new b57((cb4) this.j.b, (byte) 11), this.k, new nu3(this.d.c, 0, f77Var), this.l, b(f77Var), this, ue3Var, k07Var.f, this.m, this.n, spc.T(k07Var.h), null);
    }

    @Override
    public final synchronized p07 i() {
        return this.u;
    }

    @Override
    public final void m(ufc ufcVar) {
        this.t = ufcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        vq8 vq8Var = this.g;
        vq8Var.getClass();
        qu3 qu3Var = this.k;
        qu3Var.q(myLooper, vq8Var);
        qu3Var.a();
        u();
    }

    @Override
    public final void o(h17 h17Var) {
        r3a[] r3aVarArr;
        e79 e79Var = (e79) h17Var;
        if (e79Var.P) {
            for (r3a r3aVar : e79Var.M) {
                r3aVar.l();
                ku3 ku3Var = r3aVar.h;
                if (ku3Var != null) {
                    ku3Var.c(r3aVar.e);
                    r3aVar.h = null;
                    r3aVar.g = null;
                }
            }
        }
        e79Var.y.g0(e79Var);
        e79Var.I.removeCallbacksAndMessages(null);
        e79Var.J = null;
        e79Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(p07 p07Var) {
        this.u = p07Var;
    }

    public final void u() {
        j07 j07Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        p07 i = i();
        if (z2) {
            j07Var = i.c;
        } else {
            j07Var = null;
        }
        y4c zxaVar = new zxa(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, j07Var);
        if (this.o) {
            zxaVar = new np6(zxaVar, (byte) 1);
        }
        n(zxaVar);
    }

    public final void v(long j, v9a v9aVar, boolean z) {
        if (!this.s || !v9aVar.e()) {
            this.s = !v9aVar.e();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean d = v9aVar.d();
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
