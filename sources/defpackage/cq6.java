package defpackage;
public final class cq6 extends vbd {
    public final boolean l;
    public final tzb m;
    public final rzb n;
    public aq6 o;
    public zp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public cq6(uh0 uh0Var, boolean z) {
        super(uh0Var);
        boolean z2;
        if (z && uh0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new tzb();
        this.n = new rzb();
        uzb h = uh0Var.h();
        if (h != null) {
            this.o = new aq6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new aq6(new bq6(uh0Var.i()), tzb.p, aq6.h);
    }

    @Override
    public final void A(defpackage.uzb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq6.A(uzb):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final zp6 c(j47 j47Var, f27 f27Var, long j) {
        boolean z;
        zp6 zp6Var = new zp6(j47Var, f27Var, j);
        if (zp6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        uh0 uh0Var = this.k;
        zp6Var.d = uh0Var;
        if (this.r) {
            Object obj = j47Var.a;
            if (this.o.g != null && obj.equals(aq6.h)) {
                obj = this.o.g;
            }
            zp6Var.b(j47Var.a(obj));
            return zp6Var;
        }
        this.p = zp6Var;
        if (!this.q) {
            this.q = true;
            y(null, uh0Var);
        }
        return zp6Var;
    }

    public final boolean D(long j) {
        zp6 zp6Var = this.p;
        int b = this.o.b(zp6Var.a.a);
        if (b == -1) {
            return false;
        }
        aq6 aq6Var = this.o;
        rzb rzbVar = this.n;
        aq6Var.f(b, rzbVar, false);
        long j2 = rzbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zp6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(tx6 tx6Var) {
        return this.k.a(tx6Var);
    }

    @Override
    public final void o(ly6 ly6Var) {
        zp6 zp6Var = (zp6) ly6Var;
        if (zp6Var.e != null) {
            uh0 uh0Var = zp6Var.d;
            uh0Var.getClass();
            uh0Var.o(zp6Var.e);
        }
        if (ly6Var == this.p) {
            this.p = null;
        }
    }

    @Override
    public final void q() {
        this.r = false;
        this.q = false;
        super.q();
    }

    @Override
    public final void t(tx6 tx6Var) {
        f0c f0cVar;
        if (this.s) {
            aq6 aq6Var = this.o;
            uzb uzbVar = aq6Var.e;
            if (uzbVar instanceof f0c) {
                f0cVar = new f0c(((f0c) uzbVar).e, tx6Var);
            } else {
                f0cVar = new f0c(uzbVar, tx6Var);
            }
            this.o = new aq6(f0cVar, aq6Var.f, aq6Var.g);
        } else {
            this.o = new aq6(new bq6(tx6Var), tzb.p, aq6.h);
        }
        this.k.t(tx6Var);
    }

    @Override
    public final j47 z(j47 j47Var) {
        Object obj = j47Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = aq6.h;
        }
        return j47Var.a(obj);
    }
}
