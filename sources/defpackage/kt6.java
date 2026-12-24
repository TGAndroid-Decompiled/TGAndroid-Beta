package defpackage;
public final class kt6 extends whd {
    public final boolean l;
    public final x4c m;
    public final v4c n;
    public it6 o;
    public ht6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public kt6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        boolean z2;
        if (z && bi0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new x4c();
        this.n = new v4c();
        y4c h = bi0Var.h();
        if (h != null) {
            this.o = new it6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new it6(new jt6(bi0Var.i()), x4c.p, it6.h);
    }

    @Override
    public final void A(defpackage.y4c r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt6.A(y4c):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final ht6 c(f77 f77Var, ue3 ue3Var, long j) {
        boolean z;
        ht6 ht6Var = new ht6(f77Var, ue3Var, j);
        if (ht6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        vaf.p(z);
        bi0 bi0Var = this.k;
        ht6Var.d = bi0Var;
        if (this.r) {
            Object obj = f77Var.a;
            if (this.o.g != null && obj.equals(it6.h)) {
                obj = this.o.g;
            }
            ht6Var.b(f77Var.a(obj));
            return ht6Var;
        }
        this.p = ht6Var;
        if (!this.q) {
            this.q = true;
            y(null, bi0Var);
        }
        return ht6Var;
    }

    public final boolean D(long j) {
        ht6 ht6Var = this.p;
        int b = this.o.b(ht6Var.a.a);
        if (b == -1) {
            return false;
        }
        it6 it6Var = this.o;
        v4c v4cVar = this.n;
        it6Var.f(b, v4cVar, false);
        long j2 = v4cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        ht6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(p07 p07Var) {
        return this.k.a(p07Var);
    }

    @Override
    public final void o(h17 h17Var) {
        ht6 ht6Var = (ht6) h17Var;
        if (ht6Var.e != null) {
            bi0 bi0Var = ht6Var.d;
            bi0Var.getClass();
            bi0Var.o(ht6Var.e);
        }
        if (h17Var == this.p) {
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
    public final void t(p07 p07Var) {
        n5c n5cVar;
        if (this.s) {
            it6 it6Var = this.o;
            y4c y4cVar = it6Var.e;
            if (y4cVar instanceof n5c) {
                n5cVar = new n5c(((n5c) y4cVar).e, p07Var);
            } else {
                n5cVar = new n5c(y4cVar, p07Var);
            }
            this.o = new it6(n5cVar, it6Var.f, it6Var.g);
        } else {
            this.o = new it6(new jt6(p07Var), x4c.p, it6.h);
        }
        this.k.t(p07Var);
    }

    @Override
    public final f77 z(f77 f77Var) {
        Object obj = f77Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = it6.h;
        }
        return f77Var.a(obj);
    }
}
