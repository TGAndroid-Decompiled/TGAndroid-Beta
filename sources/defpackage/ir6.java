package defpackage;
public final class ir6 extends gcd {
    public final boolean l;
    public final i0c m;
    public final g0c n;
    public gr6 o;
    public fr6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public ir6(bi0 bi0Var, boolean z) {
        super(bi0Var);
        boolean z2;
        if (z && bi0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new i0c();
        this.n = new g0c();
        j0c h = bi0Var.h();
        if (h != null) {
            this.o = new gr6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new gr6(new hr6(bi0Var.i()), i0c.p, gr6.h);
    }

    @Override
    public final void A(defpackage.j0c r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir6.A(j0c):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final fr6 c(b57 b57Var, x27 x27Var, long j) {
        boolean z;
        fr6 fr6Var = new fr6(b57Var, x27Var, j);
        if (fr6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        bi0 bi0Var = this.k;
        fr6Var.d = bi0Var;
        if (this.r) {
            Object obj = b57Var.a;
            if (this.o.g != null && obj.equals(gr6.h)) {
                obj = this.o.g;
            }
            fr6Var.b(b57Var.a(obj));
            return fr6Var;
        }
        this.p = fr6Var;
        if (!this.q) {
            this.q = true;
            y(null, bi0Var);
        }
        return fr6Var;
    }

    public final boolean D(long j) {
        fr6 fr6Var = this.p;
        int b = this.o.b(fr6Var.a.a);
        if (b == -1) {
            return false;
        }
        gr6 gr6Var = this.o;
        g0c g0cVar = this.n;
        gr6Var.f(b, g0cVar, false);
        long j2 = g0cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        fr6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(my6 my6Var) {
        return this.k.a(my6Var);
    }

    @Override
    public final void o(ez6 ez6Var) {
        fr6 fr6Var = (fr6) ez6Var;
        if (fr6Var.e != null) {
            bi0 bi0Var = fr6Var.d;
            bi0Var.getClass();
            bi0Var.o(fr6Var.e);
        }
        if (ez6Var == this.p) {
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
    public final void t(my6 my6Var) {
        u0c u0cVar;
        if (this.s) {
            gr6 gr6Var = this.o;
            j0c j0cVar = gr6Var.e;
            if (j0cVar instanceof u0c) {
                u0cVar = new u0c(((u0c) j0cVar).e, my6Var);
            } else {
                u0cVar = new u0c(j0cVar, my6Var);
            }
            this.o = new gr6(u0cVar, gr6Var.f, gr6Var.g);
        } else {
            this.o = new gr6(new hr6(my6Var), i0c.p, gr6.h);
        }
        this.k.t(my6Var);
    }

    @Override
    public final b57 z(b57 b57Var) {
        Object obj = b57Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = gr6.h;
        }
        return b57Var.a(obj);
    }
}
