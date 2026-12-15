package defpackage;
public final class es6 extends ied {
    public final boolean l;
    public final g2c m;
    public final e2c n;
    public cs6 o;
    public bs6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public es6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        boolean z2;
        if (z && bi0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new g2c();
        this.n = new e2c();
        h2c h = bi0Var.h();
        if (h != null) {
            this.o = new cs6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new cs6(new ds6(bi0Var.i()), g2c.p, cs6.h);
    }

    @Override
    public final void A(defpackage.h2c r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es6.A(h2c):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final bs6 c(z57 z57Var, v37 v37Var, long j) {
        boolean z;
        bs6 bs6Var = new bs6(z57Var, v37Var, j);
        if (bs6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        k7f.p(z);
        bi0 bi0Var = this.k;
        bs6Var.d = bi0Var;
        if (this.r) {
            Object obj = z57Var.a;
            if (this.o.g != null && obj.equals(cs6.h)) {
                obj = this.o.g;
            }
            bs6Var.b(z57Var.a(obj));
            return bs6Var;
        }
        this.p = bs6Var;
        if (!this.q) {
            this.q = true;
            y(null, bi0Var);
        }
        return bs6Var;
    }

    public final boolean D(long j) {
        bs6 bs6Var = this.p;
        int b = this.o.b(bs6Var.a.a);
        if (b == -1) {
            return false;
        }
        cs6 cs6Var = this.o;
        e2c e2cVar = this.n;
        cs6Var.f(b, e2cVar, false);
        long j2 = e2cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        bs6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(kz6 kz6Var) {
        return this.k.a(kz6Var);
    }

    @Override
    public final void o(c07 c07Var) {
        bs6 bs6Var = (bs6) c07Var;
        if (bs6Var.e != null) {
            bi0 bi0Var = bs6Var.d;
            bi0Var.getClass();
            bi0Var.o(bs6Var.e);
        }
        if (c07Var == this.p) {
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
    public final void t(kz6 kz6Var) {
        t2c t2cVar;
        if (this.s) {
            cs6 cs6Var = this.o;
            h2c h2cVar = cs6Var.e;
            if (h2cVar instanceof t2c) {
                t2cVar = new t2c(((t2c) h2cVar).e, kz6Var);
            } else {
                t2cVar = new t2c(h2cVar, kz6Var);
            }
            this.o = new cs6(t2cVar, cs6Var.f, cs6Var.g);
        } else {
            this.o = new cs6(new ds6(kz6Var), g2c.p, cs6.h);
        }
        this.k.t(kz6Var);
    }

    @Override
    public final z57 z(z57 z57Var) {
        Object obj = z57Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = cs6.h;
        }
        return z57Var.a(obj);
    }
}
