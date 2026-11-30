package defpackage;
public final class rm6 extends f6d {
    public final boolean l;
    public final pub m;
    public final nub n;
    public pm6 o;
    public om6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public rm6(rg0 rg0Var, boolean z) {
        super(rg0Var);
        boolean z2;
        if (z && rg0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new pub();
        this.n = new nub();
        qub h = rg0Var.h();
        if (h != null) {
            this.o = new pm6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new pm6(new qm6(rg0Var.i()), pub.p, pm6.h);
    }

    @Override
    public final void A(defpackage.qub r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm6.A(qub):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final om6 c(z07 z07Var, vy6 vy6Var, long j) {
        boolean z;
        om6 om6Var = new om6(z07Var, vy6Var, j);
        if (om6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        rg0 rg0Var = this.k;
        om6Var.d = rg0Var;
        if (this.r) {
            Object obj = z07Var.a;
            if (this.o.g != null && obj.equals(pm6.h)) {
                obj = this.o.g;
            }
            om6Var.b(z07Var.a(obj));
            return om6Var;
        }
        this.p = om6Var;
        if (!this.q) {
            this.q = true;
            y(null, rg0Var);
        }
        return om6Var;
    }

    public final boolean D(long j) {
        om6 om6Var = this.p;
        int b = this.o.b(om6Var.a.a);
        if (b == -1) {
            return false;
        }
        pm6 pm6Var = this.o;
        nub nubVar = this.n;
        pm6Var.f(b, nubVar, false);
        long j2 = nubVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        om6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(ju6 ju6Var) {
        return this.k.a(ju6Var);
    }

    @Override
    public final void o(bv6 bv6Var) {
        om6 om6Var = (om6) bv6Var;
        if (om6Var.e != null) {
            rg0 rg0Var = om6Var.d;
            rg0Var.getClass();
            rg0Var.o(om6Var.e);
        }
        if (bv6Var == this.p) {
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
    public final void t(ju6 ju6Var) {
        bvb bvbVar;
        if (this.s) {
            pm6 pm6Var = this.o;
            qub qubVar = pm6Var.e;
            if (qubVar instanceof bvb) {
                bvbVar = new bvb(((bvb) qubVar).e, ju6Var);
            } else {
                bvbVar = new bvb(qubVar, ju6Var);
            }
            this.o = new pm6(bvbVar, pm6Var.f, pm6Var.g);
        } else {
            this.o = new pm6(new qm6(ju6Var), pub.p, pm6.h);
        }
        this.k.t(ju6Var);
    }

    @Override
    public final z07 z(z07 z07Var) {
        Object obj = z07Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = pm6.h;
        }
        return z07Var.a(obj);
    }
}
