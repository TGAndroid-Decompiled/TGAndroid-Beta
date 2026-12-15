package defpackage;
public final class hs6 extends med {
    public final boolean l;
    public final k2c m;
    public final i2c n;
    public fs6 o;
    public es6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public hs6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        boolean z2;
        if (z && bi0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new k2c();
        this.n = new i2c();
        l2c h = bi0Var.h();
        if (h != null) {
            this.o = new fs6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new fs6(new gs6(bi0Var.i()), k2c.p, fs6.h);
    }

    @Override
    public final void A(defpackage.l2c r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs6.A(l2c):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final es6 c(c67 c67Var, y37 y37Var, long j) {
        boolean z;
        es6 es6Var = new es6(c67Var, y37Var, j);
        if (es6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        o7f.p(z);
        bi0 bi0Var = this.k;
        es6Var.d = bi0Var;
        if (this.r) {
            Object obj = c67Var.a;
            if (this.o.g != null && obj.equals(fs6.h)) {
                obj = this.o.g;
            }
            es6Var.b(c67Var.a(obj));
            return es6Var;
        }
        this.p = es6Var;
        if (!this.q) {
            this.q = true;
            y(null, bi0Var);
        }
        return es6Var;
    }

    public final boolean D(long j) {
        es6 es6Var = this.p;
        int b = this.o.b(es6Var.a.a);
        if (b == -1) {
            return false;
        }
        fs6 fs6Var = this.o;
        i2c i2cVar = this.n;
        fs6Var.f(b, i2cVar, false);
        long j2 = i2cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        es6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(nz6 nz6Var) {
        return this.k.a(nz6Var);
    }

    @Override
    public final void o(f07 f07Var) {
        es6 es6Var = (es6) f07Var;
        if (es6Var.e != null) {
            bi0 bi0Var = es6Var.d;
            bi0Var.getClass();
            bi0Var.o(es6Var.e);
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
        x2c x2cVar;
        if (this.s) {
            fs6 fs6Var = this.o;
            l2c l2cVar = fs6Var.e;
            if (l2cVar instanceof x2c) {
                x2cVar = new x2c(((x2c) l2cVar).e, nz6Var);
            } else {
                x2cVar = new x2c(l2cVar, nz6Var);
            }
            this.o = new fs6(x2cVar, fs6Var.f, fs6Var.g);
        } else {
            this.o = new fs6(new gs6(nz6Var), k2c.p, fs6.h);
        }
        this.k.t(nz6Var);
    }

    @Override
    public final c67 z(c67 c67Var) {
        Object obj = c67Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = fs6.h;
        }
        return c67Var.a(obj);
    }
}
