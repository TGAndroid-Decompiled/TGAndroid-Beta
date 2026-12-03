package defpackage;
public final class kp6 extends aad {
    public final boolean l;
    public final vxb m;
    public final txb n;
    public ip6 o;
    public hp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public kp6(ph0 ph0Var, boolean z) {
        super(ph0Var);
        boolean z2;
        if (z && ph0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new vxb();
        this.n = new txb();
        wxb h = ph0Var.h();
        if (h != null) {
            this.o = new ip6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new ip6(new jp6(ph0Var.i()), vxb.p, ip6.h);
    }

    @Override
    public final void A(defpackage.wxb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp6.A(wxb):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final hp6 c(r37 r37Var, n17 n17Var, long j) {
        boolean z;
        hp6 hp6Var = new hp6(r37Var, n17Var, j);
        if (hp6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        ph0 ph0Var = this.k;
        hp6Var.d = ph0Var;
        if (this.r) {
            Object obj = r37Var.a;
            if (this.o.g != null && obj.equals(ip6.h)) {
                obj = this.o.g;
            }
            hp6Var.b(r37Var.a(obj));
            return hp6Var;
        }
        this.p = hp6Var;
        if (!this.q) {
            this.q = true;
            y(null, ph0Var);
        }
        return hp6Var;
    }

    public final boolean D(long j) {
        hp6 hp6Var = this.p;
        int b = this.o.b(hp6Var.a.a);
        if (b == -1) {
            return false;
        }
        ip6 ip6Var = this.o;
        txb txbVar = this.n;
        ip6Var.f(b, txbVar, false);
        long j2 = txbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        hp6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(bx6 bx6Var) {
        return this.k.a(bx6Var);
    }

    @Override
    public final void o(tx6 tx6Var) {
        hp6 hp6Var = (hp6) tx6Var;
        if (hp6Var.e != null) {
            ph0 ph0Var = hp6Var.d;
            ph0Var.getClass();
            ph0Var.o(hp6Var.e);
        }
        if (tx6Var == this.p) {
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
    public final void t(bx6 bx6Var) {
        iyb iybVar;
        if (this.s) {
            ip6 ip6Var = this.o;
            wxb wxbVar = ip6Var.e;
            if (wxbVar instanceof iyb) {
                iybVar = new iyb(((iyb) wxbVar).e, bx6Var);
            } else {
                iybVar = new iyb(wxbVar, bx6Var);
            }
            this.o = new ip6(iybVar, ip6Var.f, ip6Var.g);
        } else {
            this.o = new ip6(new jp6(bx6Var), vxb.p, ip6.h);
        }
        this.k.t(bx6Var);
    }

    @Override
    public final r37 z(r37 r37Var) {
        Object obj = r37Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = ip6.h;
        }
        return r37Var.a(obj);
    }
}
