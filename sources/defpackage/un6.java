package defpackage;
public final class un6 extends y7d {
    public final boolean l;
    public final wvb m;
    public final uvb n;
    public sn6 o;
    public rn6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public un6(rg0 rg0Var, boolean z) {
        super(rg0Var);
        boolean z2;
        if (z && rg0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new wvb();
        this.n = new uvb();
        xvb h = rg0Var.h();
        if (h != null) {
            this.o = new sn6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new sn6(new tn6(rg0Var.i()), wvb.p, sn6.h);
    }

    @Override
    public final void A(defpackage.xvb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un6.A(xvb):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final rn6 c(a27 a27Var, wz6 wz6Var, long j) {
        boolean z;
        rn6 rn6Var = new rn6(a27Var, wz6Var, j);
        if (rn6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        rg0 rg0Var = this.k;
        rn6Var.d = rg0Var;
        if (this.r) {
            Object obj = a27Var.a;
            if (this.o.g != null && obj.equals(sn6.h)) {
                obj = this.o.g;
            }
            rn6Var.b(a27Var.a(obj));
            return rn6Var;
        }
        this.p = rn6Var;
        if (!this.q) {
            this.q = true;
            y(null, rg0Var);
        }
        return rn6Var;
    }

    public final boolean D(long j) {
        rn6 rn6Var = this.p;
        int b = this.o.b(rn6Var.a.a);
        if (b == -1) {
            return false;
        }
        sn6 sn6Var = this.o;
        uvb uvbVar = this.n;
        sn6Var.f(b, uvbVar, false);
        long j2 = uvbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        rn6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(lv6 lv6Var) {
        return this.k.a(lv6Var);
    }

    @Override
    public final void o(ew6 ew6Var) {
        rn6 rn6Var = (rn6) ew6Var;
        if (rn6Var.e != null) {
            rg0 rg0Var = rn6Var.d;
            rg0Var.getClass();
            rg0Var.o(rn6Var.e);
        }
        if (ew6Var == this.p) {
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
    public final void t(lv6 lv6Var) {
        iwb iwbVar;
        if (this.s) {
            sn6 sn6Var = this.o;
            xvb xvbVar = sn6Var.e;
            if (xvbVar instanceof iwb) {
                iwbVar = new iwb(((iwb) xvbVar).e, lv6Var);
            } else {
                iwbVar = new iwb(xvbVar, lv6Var);
            }
            this.o = new sn6(iwbVar, sn6Var.f, sn6Var.g);
        } else {
            this.o = new sn6(new tn6(lv6Var), wvb.p, sn6.h);
        }
        this.k.t(lv6Var);
    }

    @Override
    public final a27 z(a27 a27Var) {
        Object obj = a27Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = sn6.h;
        }
        return a27Var.a(obj);
    }
}
