package defpackage;
public final class lp6 extends bad {
    public final boolean l;
    public final wxb m;
    public final uxb n;
    public jp6 o;
    public ip6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public lp6(ph0 ph0Var, boolean z) {
        super(ph0Var);
        boolean z2;
        if (z && ph0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new wxb();
        this.n = new uxb();
        xxb h = ph0Var.h();
        if (h != null) {
            this.o = new jp6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new jp6(new kp6(ph0Var.i()), wxb.p, jp6.h);
    }

    @Override
    public final void A(defpackage.xxb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp6.A(xxb):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final ip6 c(s37 s37Var, o17 o17Var, long j) {
        boolean z;
        ip6 ip6Var = new ip6(s37Var, o17Var, j);
        if (ip6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        ph0 ph0Var = this.k;
        ip6Var.d = ph0Var;
        if (this.r) {
            Object obj = s37Var.a;
            if (this.o.g != null && obj.equals(jp6.h)) {
                obj = this.o.g;
            }
            ip6Var.b(s37Var.a(obj));
            return ip6Var;
        }
        this.p = ip6Var;
        if (!this.q) {
            this.q = true;
            y(null, ph0Var);
        }
        return ip6Var;
    }

    public final boolean D(long j) {
        ip6 ip6Var = this.p;
        int b = this.o.b(ip6Var.a.a);
        if (b == -1) {
            return false;
        }
        jp6 jp6Var = this.o;
        uxb uxbVar = this.n;
        jp6Var.f(b, uxbVar, false);
        long j2 = uxbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        ip6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(cx6 cx6Var) {
        return this.k.a(cx6Var);
    }

    @Override
    public final void o(ux6 ux6Var) {
        ip6 ip6Var = (ip6) ux6Var;
        if (ip6Var.e != null) {
            ph0 ph0Var = ip6Var.d;
            ph0Var.getClass();
            ph0Var.o(ip6Var.e);
        }
        if (ux6Var == this.p) {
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
    public final void t(cx6 cx6Var) {
        jyb jybVar;
        if (this.s) {
            jp6 jp6Var = this.o;
            xxb xxbVar = jp6Var.e;
            if (xxbVar instanceof jyb) {
                jybVar = new jyb(((jyb) xxbVar).e, cx6Var);
            } else {
                jybVar = new jyb(xxbVar, cx6Var);
            }
            this.o = new jp6(jybVar, jp6Var.f, jp6Var.g);
        } else {
            this.o = new jp6(new kp6(cx6Var), wxb.p, jp6.h);
        }
        this.k.t(cx6Var);
    }

    @Override
    public final s37 z(s37 s37Var) {
        Object obj = s37Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = jp6.h;
        }
        return s37Var.a(obj);
    }
}
