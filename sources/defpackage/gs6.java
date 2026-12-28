package defpackage;
public final class gs6 extends b1g {
    public final boolean l;
    public final bne m;
    public final zme n;
    public es6 o;
    public ds6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public gs6(ri0 ri0Var, boolean z) {
        super(ri0Var);
        boolean z2;
        if (z && ri0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new bne();
        this.n = new zme();
        cne h = ri0Var.h();
        if (h != null) {
            this.o = new es6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new es6(new fs6(ri0Var.i()), bne.p, es6.h);
    }

    @Override
    public final void A(defpackage.cne r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs6.A(cne):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final ds6 c(a67 a67Var, bl2 bl2Var, long j) {
        boolean z;
        ds6 ds6Var = new ds6(a67Var, bl2Var, j);
        if (ds6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        ri0 ri0Var = this.k;
        ds6Var.d = ri0Var;
        if (this.r) {
            Object obj = a67Var.a;
            if (this.o.g != null && obj.equals(es6.h)) {
                obj = this.o.g;
            }
            ds6Var.a(a67Var.a(obj));
            return ds6Var;
        }
        this.p = ds6Var;
        if (!this.q) {
            this.q = true;
            y(null, ri0Var);
        }
        return ds6Var;
    }

    public final boolean D(long j) {
        ds6 ds6Var = this.p;
        int b = this.o.b(ds6Var.a.a);
        if (b == -1) {
            return false;
        }
        es6 es6Var = this.o;
        zme zmeVar = this.n;
        es6Var.f(b, zmeVar, false);
        long j2 = zmeVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        ds6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(nz6 nz6Var) {
        return this.k.a(nz6Var);
    }

    @Override
    public final void o(f07 f07Var) {
        ds6 ds6Var = (ds6) f07Var;
        if (ds6Var.e != null) {
            ri0 ri0Var = ds6Var.d;
            ri0Var.getClass();
            ri0Var.o(ds6Var.e);
        }
        if (f07Var == this.p) {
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
    public final void t(nz6 nz6Var) {
        rne rneVar;
        if (this.s) {
            es6 es6Var = this.o;
            cne cneVar = es6Var.e;
            if (cneVar instanceof rne) {
                rneVar = new rne(((rne) cneVar).e, nz6Var);
            } else {
                rneVar = new rne(cneVar, nz6Var);
            }
            this.o = new es6(rneVar, es6Var.f, es6Var.g);
        } else {
            this.o = new es6(new fs6(nz6Var), bne.p, es6.h);
        }
        this.k.t(nz6Var);
    }

    @Override
    public final a67 z(a67 a67Var) {
        Object obj = a67Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = es6.h;
        }
        return a67Var.a(obj);
    }
}
