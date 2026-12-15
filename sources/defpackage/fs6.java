package defpackage;
public final class fs6 extends ked {
    public final boolean l;
    public final i2c m;
    public final g2c n;
    public ds6 o;
    public cs6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public fs6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        boolean z2;
        if (z && bi0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new i2c();
        this.n = new g2c();
        j2c h = bi0Var.h();
        if (h != null) {
            this.o = new ds6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new ds6(new es6(bi0Var.i()), i2c.p, ds6.h);
    }

    @Override
    public final void A(defpackage.j2c r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs6.A(j2c):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final cs6 c(a67 a67Var, w37 w37Var, long j) {
        boolean z;
        cs6 cs6Var = new cs6(a67Var, w37Var, j);
        if (cs6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        m7f.p(z);
        bi0 bi0Var = this.k;
        cs6Var.d = bi0Var;
        if (this.r) {
            Object obj = a67Var.a;
            if (this.o.g != null && obj.equals(ds6.h)) {
                obj = this.o.g;
            }
            cs6Var.b(a67Var.a(obj));
            return cs6Var;
        }
        this.p = cs6Var;
        if (!this.q) {
            this.q = true;
            y(null, bi0Var);
        }
        return cs6Var;
    }

    public final boolean D(long j) {
        cs6 cs6Var = this.p;
        int b = this.o.b(cs6Var.a.a);
        if (b == -1) {
            return false;
        }
        ds6 ds6Var = this.o;
        g2c g2cVar = this.n;
        ds6Var.f(b, g2cVar, false);
        long j2 = g2cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        cs6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(lz6 lz6Var) {
        return this.k.a(lz6Var);
    }

    @Override
    public final void o(d07 d07Var) {
        cs6 cs6Var = (cs6) d07Var;
        if (cs6Var.e != null) {
            bi0 bi0Var = cs6Var.d;
            bi0Var.getClass();
            bi0Var.o(cs6Var.e);
        }
        if (d07Var == this.p) {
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
    public final void t(lz6 lz6Var) {
        v2c v2cVar;
        if (this.s) {
            ds6 ds6Var = this.o;
            j2c j2cVar = ds6Var.e;
            if (j2cVar instanceof v2c) {
                v2cVar = new v2c(((v2c) j2cVar).e, lz6Var);
            } else {
                v2cVar = new v2c(j2cVar, lz6Var);
            }
            this.o = new ds6(v2cVar, ds6Var.f, ds6Var.g);
        } else {
            this.o = new ds6(new es6(lz6Var), i2c.p, ds6.h);
        }
        this.k.t(lz6Var);
    }

    @Override
    public final a67 z(a67 a67Var) {
        Object obj = a67Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = ds6.h;
        }
        return a67Var.a(obj);
    }
}
