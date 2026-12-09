package defpackage;
public final class jr6 extends ocd {
    public final boolean l;
    public final n0c m;
    public final l0c n;
    public hr6 o;
    public gr6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public jr6(ai0 ai0Var, boolean z) {
        super(ai0Var);
        boolean z2;
        if (z && ai0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new n0c();
        this.n = new l0c();
        o0c h = ai0Var.h();
        if (h != null) {
            this.o = new hr6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new hr6(new ir6(ai0Var.i()), n0c.p, hr6.h);
    }

    @Override
    public final void A(defpackage.o0c r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr6.A(o0c):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final gr6 c(n57 n57Var, j37 j37Var, long j) {
        boolean z;
        gr6 gr6Var = new gr6(n57Var, j37Var, j);
        if (gr6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        ai0 ai0Var = this.k;
        gr6Var.d = ai0Var;
        if (this.r) {
            Object obj = n57Var.a;
            if (this.o.g != null && obj.equals(hr6.h)) {
                obj = this.o.g;
            }
            gr6Var.b(n57Var.a(obj));
            return gr6Var;
        }
        this.p = gr6Var;
        if (!this.q) {
            this.q = true;
            y(null, ai0Var);
        }
        return gr6Var;
    }

    public final boolean D(long j) {
        gr6 gr6Var = this.p;
        int b = this.o.b(gr6Var.a.a);
        if (b == -1) {
            return false;
        }
        hr6 hr6Var = this.o;
        l0c l0cVar = this.n;
        hr6Var.f(b, l0cVar, false);
        long j2 = l0cVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        gr6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(yy6 yy6Var) {
        return this.k.a(yy6Var);
    }

    @Override
    public final void o(qz6 qz6Var) {
        gr6 gr6Var = (gr6) qz6Var;
        if (gr6Var.e != null) {
            ai0 ai0Var = gr6Var.d;
            ai0Var.getClass();
            ai0Var.o(gr6Var.e);
        }
        if (qz6Var == this.p) {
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
    public final void t(yy6 yy6Var) {
        z0c z0cVar;
        if (this.s) {
            hr6 hr6Var = this.o;
            o0c o0cVar = hr6Var.e;
            if (o0cVar instanceof z0c) {
                z0cVar = new z0c(((z0c) o0cVar).e, yy6Var);
            } else {
                z0cVar = new z0c(o0cVar, yy6Var);
            }
            this.o = new hr6(z0cVar, hr6Var.f, hr6Var.g);
        } else {
            this.o = new hr6(new ir6(yy6Var), n0c.p, hr6.h);
        }
        this.k.t(yy6Var);
    }

    @Override
    public final n57 z(n57 n57Var) {
        Object obj = n57Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = hr6.h;
        }
        return n57Var.a(obj);
    }
}
