package defpackage;
public final class mp6 extends aad {
    public final boolean l;
    public final vxb m;
    public final txb n;
    public kp6 o;
    public jp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public mp6(qh0 qh0Var, boolean z) {
        super(qh0Var);
        boolean z2;
        if (z && qh0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new vxb();
        this.n = new txb();
        wxb h = qh0Var.h();
        if (h != null) {
            this.o = new kp6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new kp6(new lp6(qh0Var.i()), vxb.p, kp6.h);
    }

    @Override
    public final void A(defpackage.wxb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp6.A(wxb):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final jp6 c(t37 t37Var, p17 p17Var, long j) {
        boolean z;
        jp6 jp6Var = new jp6(t37Var, p17Var, j);
        if (jp6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        qh0 qh0Var = this.k;
        jp6Var.d = qh0Var;
        if (this.r) {
            Object obj = t37Var.a;
            if (this.o.g != null && obj.equals(kp6.h)) {
                obj = this.o.g;
            }
            jp6Var.b(t37Var.a(obj));
            return jp6Var;
        }
        this.p = jp6Var;
        if (!this.q) {
            this.q = true;
            y(null, qh0Var);
        }
        return jp6Var;
    }

    public final boolean D(long j) {
        jp6 jp6Var = this.p;
        int b = this.o.b(jp6Var.a.a);
        if (b == -1) {
            return false;
        }
        kp6 kp6Var = this.o;
        txb txbVar = this.n;
        kp6Var.f(b, txbVar, false);
        long j2 = txbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        jp6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(dx6 dx6Var) {
        return this.k.a(dx6Var);
    }

    @Override
    public final void o(vx6 vx6Var) {
        jp6 jp6Var = (jp6) vx6Var;
        if (jp6Var.e != null) {
            qh0 qh0Var = jp6Var.d;
            qh0Var.getClass();
            qh0Var.o(jp6Var.e);
        }
        if (vx6Var == this.p) {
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
    public final void t(dx6 dx6Var) {
        iyb iybVar;
        if (this.s) {
            kp6 kp6Var = this.o;
            wxb wxbVar = kp6Var.e;
            if (wxbVar instanceof iyb) {
                iybVar = new iyb(((iyb) wxbVar).e, dx6Var);
            } else {
                iybVar = new iyb(wxbVar, dx6Var);
            }
            this.o = new kp6(iybVar, kp6Var.f, kp6Var.g);
        } else {
            this.o = new kp6(new lp6(dx6Var), vxb.p, kp6.h);
        }
        this.k.t(dx6Var);
    }

    @Override
    public final t37 z(t37 t37Var) {
        Object obj = t37Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = kp6.h;
        }
        return t37Var.a(obj);
    }
}
