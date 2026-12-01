package defpackage;
public final class ro6 extends c9d {
    public final boolean l;
    public final dxb m;
    public final bxb n;
    public po6 o;
    public oo6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public ro6(ch0 ch0Var, boolean z) {
        super(ch0Var);
        boolean z2;
        if (z && ch0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new dxb();
        this.n = new bxb();
        exb h = ch0Var.h();
        if (h != null) {
            this.o = new po6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new po6(new qo6(ch0Var.i()), dxb.p, po6.h);
    }

    @Override
    public final void A(defpackage.exb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro6.A(exb):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final oo6 c(y27 y27Var, u07 u07Var, long j) {
        boolean z;
        oo6 oo6Var = new oo6(y27Var, u07Var, j);
        if (oo6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        y1f.p(z);
        ch0 ch0Var = this.k;
        oo6Var.d = ch0Var;
        if (this.r) {
            Object obj = y27Var.a;
            if (this.o.g != null && obj.equals(po6.h)) {
                obj = this.o.g;
            }
            oo6Var.b(y27Var.a(obj));
            return oo6Var;
        }
        this.p = oo6Var;
        if (!this.q) {
            this.q = true;
            y(null, ch0Var);
        }
        return oo6Var;
    }

    public final boolean D(long j) {
        oo6 oo6Var = this.p;
        int b = this.o.b(oo6Var.a.a);
        if (b == -1) {
            return false;
        }
        po6 po6Var = this.o;
        bxb bxbVar = this.n;
        po6Var.f(b, bxbVar, false);
        long j2 = bxbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        oo6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(iw6 iw6Var) {
        return this.k.a(iw6Var);
    }

    @Override
    public final void o(bx6 bx6Var) {
        oo6 oo6Var = (oo6) bx6Var;
        if (oo6Var.e != null) {
            ch0 ch0Var = oo6Var.d;
            ch0Var.getClass();
            ch0Var.o(oo6Var.e);
        }
        if (bx6Var == this.p) {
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
    public final void t(iw6 iw6Var) {
        qxb qxbVar;
        if (this.s) {
            po6 po6Var = this.o;
            exb exbVar = po6Var.e;
            if (exbVar instanceof qxb) {
                qxbVar = new qxb(((qxb) exbVar).e, iw6Var);
            } else {
                qxbVar = new qxb(exbVar, iw6Var);
            }
            this.o = new po6(qxbVar, po6Var.f, po6Var.g);
        } else {
            this.o = new po6(new qo6(iw6Var), dxb.p, po6.h);
        }
        this.k.t(iw6Var);
    }

    @Override
    public final y27 z(y27 y27Var) {
        Object obj = y27Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = po6.h;
        }
        return y27Var.a(obj);
    }
}
