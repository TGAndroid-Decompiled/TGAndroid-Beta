package defpackage;
public final class cs6 extends zdd {
    public final boolean l;
    public final z1c m;
    public final x1c n;
    public as6 o;
    public zr6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public cs6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        boolean z2;
        if (z && bi0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new z1c();
        this.n = new x1c();
        a2c h = bi0Var.h();
        if (h != null) {
            this.o = new as6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new as6(new bs6(bi0Var.i()), z1c.p, as6.h);
    }

    @Override
    public final void A(defpackage.a2c r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs6.A(a2c):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final zr6 c(w57 w57Var, s37 s37Var, long j) {
        boolean z;
        zr6 zr6Var = new zr6(w57Var, s37Var, j);
        if (zr6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z);
        bi0 bi0Var = this.k;
        zr6Var.d = bi0Var;
        if (this.r) {
            Object obj = w57Var.a;
            if (this.o.g != null && obj.equals(as6.h)) {
                obj = this.o.g;
            }
            zr6Var.b(w57Var.a(obj));
            return zr6Var;
        }
        this.p = zr6Var;
        if (!this.q) {
            this.q = true;
            y(null, bi0Var);
        }
        return zr6Var;
    }

    public final boolean D(long j) {
        zr6 zr6Var = this.p;
        int b = this.o.b(zr6Var.a.a);
        if (b == -1) {
            return false;
        }
        as6 as6Var = this.o;
        x1c x1cVar = this.n;
        as6Var.f(b, x1cVar, false);
        long j2 = x1cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zr6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(hz6 hz6Var) {
        return this.k.a(hz6Var);
    }

    @Override
    public final void o(zz6 zz6Var) {
        zr6 zr6Var = (zr6) zz6Var;
        if (zr6Var.e != null) {
            bi0 bi0Var = zr6Var.d;
            bi0Var.getClass();
            bi0Var.o(zr6Var.e);
        }
        if (zz6Var == this.p) {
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
    public final void t(hz6 hz6Var) {
        l2c l2cVar;
        if (this.s) {
            as6 as6Var = this.o;
            a2c a2cVar = as6Var.e;
            if (a2cVar instanceof l2c) {
                l2cVar = new l2c(((l2c) a2cVar).e, hz6Var);
            } else {
                l2cVar = new l2c(a2cVar, hz6Var);
            }
            this.o = new as6(l2cVar, as6Var.f, as6Var.g);
        } else {
            this.o = new as6(new bs6(hz6Var), z1c.p, as6.h);
        }
        this.k.t(hz6Var);
    }

    @Override
    public final w57 z(w57 w57Var) {
        Object obj = w57Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = as6.h;
        }
        return w57Var.a(obj);
    }
}
