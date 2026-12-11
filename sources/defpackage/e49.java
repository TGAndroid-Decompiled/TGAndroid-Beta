package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class e49 extends bi0 {
    public final m93 i;
    public final e68 j;
    public final yt3 k;
    public final wff l;
    public final int m;
    public final sr4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public bbc t;
    public my6 u;

    public e49(my6 my6Var, m93 m93Var, e68 e68Var, yt3 yt3Var, wff wffVar, int i, sr4 sr4Var) {
        this.u = my6Var;
        this.i = m93Var;
        this.j = e68Var;
        this.k = yt3Var;
        this.l = wffVar;
        this.m = i;
        this.n = sr4Var;
    }

    @Override
    public final boolean a(my6 my6Var) {
        hy6 hy6Var = i().b;
        hy6Var.getClass();
        hy6 hy6Var2 = my6Var.b;
        if (hy6Var2 != null && hy6Var2.a.equals(hy6Var.a) && hy6Var2.h == hy6Var.h && Objects.equals(hy6Var2.f, hy6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final ez6 c(b57 b57Var, x27 x27Var, long j) {
        o93 createDataSource = this.i.createDataSource();
        bbc bbcVar = this.t;
        if (bbcVar != null) {
            createDataSource.addTransferListener(bbcVar);
        }
        hy6 hy6Var = i().b;
        hy6Var.getClass();
        Uri uri = hy6Var.a;
        this.g.getClass();
        return new c49(uri, createDataSource, new x27((oa4) this.j.b, (byte) 11), this.k, new vt3(this.d.c, 0, b57Var), this.l, b(b57Var), this, x27Var, hy6Var.f, this.m, this.n, nkc.T(hy6Var.h), null);
    }

    @Override
    public final synchronized my6 i() {
        return this.u;
    }

    @Override
    public final void m(bbc bbcVar) {
        this.t = bbcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        zn8 zn8Var = this.g;
        zn8Var.getClass();
        yt3 yt3Var = this.k;
        yt3Var.h(myLooper, zn8Var);
        yt3Var.a();
        u();
    }

    @Override
    public final void o(ez6 ez6Var) {
        m0a[] m0aVarArr;
        c49 c49Var = (c49) ez6Var;
        if (c49Var.P) {
            for (m0a m0aVar : c49Var.M) {
                m0aVar.l();
                st3 st3Var = m0aVar.h;
                if (st3Var != null) {
                    st3Var.c(m0aVar.e);
                    m0aVar.h = null;
                    m0aVar.g = null;
                }
            }
        }
        c49Var.y.e0(c49Var);
        c49Var.I.removeCallbacksAndMessages(null);
        c49Var.J = null;
        c49Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(my6 my6Var) {
        this.u = my6Var;
    }

    public final void u() {
        gy6 gy6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        my6 i = i();
        if (z2) {
            gy6Var = i.c;
        } else {
            gy6Var = null;
        }
        j0c muaVar = new mua(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, gy6Var);
        if (this.o) {
            muaVar = new yn6(muaVar, (byte) 1);
        }
        n(muaVar);
    }

    public final void v(long j, q6a q6aVar, boolean z) {
        if (!this.s || !q6aVar.d()) {
            this.s = !q6aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = q6aVar.c();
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
