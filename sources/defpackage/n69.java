package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class n69 extends ri0 {
    public final g93 i;
    public final c18 j;
    public final fv3 k;
    public final d8i l;
    public final int m;
    public final et4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public b1f t;
    public u07 u;

    public n69(u07 u07Var, g93 g93Var, c18 c18Var, fv3 fv3Var, d8i d8iVar, int i, et4 et4Var) {
        this.u = u07Var;
        this.i = g93Var;
        this.j = c18Var;
        this.k = fv3Var;
        this.l = d8iVar;
        this.m = i;
        this.n = et4Var;
    }

    @Override
    public final boolean a(u07 u07Var) {
        p07 p07Var = i().b;
        p07Var.getClass();
        p07 p07Var2 = u07Var.b;
        if (p07Var2 != null && p07Var2.a.equals(p07Var.a) && p07Var2.h == p07Var.h && Objects.equals(p07Var2.f, p07Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final m17 c(h77 h77Var, cl2 cl2Var, long j) {
        i93 createDataSource = this.i.createDataSource();
        b1f b1fVar = this.t;
        if (b1fVar != null) {
            createDataSource.addTransferListener(b1fVar);
        }
        p07 p07Var = i().b;
        p07Var.getClass();
        Uri uri = p07Var.a;
        this.g.getClass();
        return new l69(uri, createDataSource, new d57((ac4) this.j.b, (byte) 12), this.k, new cv3(this.d.c, 0, h77Var), this.l, b(h77Var), this, cl2Var, p07Var.f, this.m, this.n, lbf.X(p07Var.h), null);
    }

    @Override
    public final synchronized u07 i() {
        return this.u;
    }

    @Override
    public final void m(b1f b1fVar) {
        this.t = b1fVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        mq8 mq8Var = this.g;
        mq8Var.getClass();
        fv3 fv3Var = this.k;
        fv3Var.o(myLooper, mq8Var);
        fv3Var.a();
        u();
    }

    @Override
    public final void o(m17 m17Var) {
        w2a[] w2aVarArr;
        l69 l69Var = (l69) m17Var;
        if (l69Var.S) {
            for (w2a w2aVar : l69Var.P) {
                w2aVar.l();
                zu3 zu3Var = w2aVar.h;
                if (zu3Var != null) {
                    zu3Var.c(w2aVar.e);
                    w2aVar.h = null;
                    w2aVar.g = null;
                }
            }
        }
        l69Var.y.Y(l69Var);
        l69Var.L.removeCallbacksAndMessages(null);
        l69Var.M = null;
        l69Var.n0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(u07 u07Var) {
        this.u = u07Var;
    }

    public final void u() {
        o07 o07Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        u07 i = i();
        if (z2) {
            o07Var = i.c;
        } else {
            o07Var = null;
        }
        dqe ewaVar = new ewa(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, o07Var);
        if (this.o) {
            ewaVar = new vp6(ewaVar, (byte) 1);
        }
        n(ewaVar);
    }

    public final void v(long j, b9a b9aVar, boolean z) {
        if (!this.s || !b9aVar.e()) {
            this.s = !b9aVar.e();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean d = b9aVar.d();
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
