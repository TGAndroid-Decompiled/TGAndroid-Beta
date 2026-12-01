package defpackage;
public final class so6 extends b9d {
    public final boolean l;
    public final bxb m;
    public final zwb n;
    public qo6 o;
    public po6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public so6(ch0 ch0Var, boolean z) {
        super(ch0Var);
        boolean z2;
        if (z && ch0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new bxb();
        this.n = new zwb();
        cxb h = ch0Var.h();
        if (h != null) {
            this.o = new qo6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new qo6(new ro6(ch0Var.i()), bxb.p, qo6.h);
    }

    @Override
    public final void A(defpackage.cxb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so6.A(cxb):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final po6 c(z27 z27Var, v07 v07Var, long j) {
        boolean z;
        po6 po6Var = new po6(z27Var, v07Var, j);
        if (po6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        ch0 ch0Var = this.k;
        po6Var.d = ch0Var;
        if (this.r) {
            Object obj = z27Var.a;
            if (this.o.g != null && obj.equals(qo6.h)) {
                obj = this.o.g;
            }
            po6Var.b(z27Var.a(obj));
            return po6Var;
        }
        this.p = po6Var;
        if (!this.q) {
            this.q = true;
            y(null, ch0Var);
        }
        return po6Var;
    }

    public final boolean D(long j) {
        po6 po6Var = this.p;
        int b = this.o.b(po6Var.a.a);
        if (b == -1) {
            return false;
        }
        qo6 qo6Var = this.o;
        zwb zwbVar = this.n;
        qo6Var.f(b, zwbVar, false);
        long j2 = zwbVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        po6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(jw6 jw6Var) {
        return this.k.a(jw6Var);
    }

    @Override
    public final void o(cx6 cx6Var) {
        po6 po6Var = (po6) cx6Var;
        if (po6Var.e != null) {
            ch0 ch0Var = po6Var.d;
            ch0Var.getClass();
            ch0Var.o(po6Var.e);
        }
        if (cx6Var == this.p) {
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
    public final void t(jw6 jw6Var) {
        oxb oxbVar;
        if (this.s) {
            qo6 qo6Var = this.o;
            cxb cxbVar = qo6Var.e;
            if (cxbVar instanceof oxb) {
                oxbVar = new oxb(((oxb) cxbVar).e, jw6Var);
            } else {
                oxbVar = new oxb(cxbVar, jw6Var);
            }
            this.o = new qo6(oxbVar, qo6Var.f, qo6Var.g);
        } else {
            this.o = new qo6(new ro6(jw6Var), bxb.p, qo6.h);
        }
        this.k.t(jw6Var);
    }

    @Override
    public final z27 z(z27 z27Var) {
        Object obj = z27Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = qo6.h;
        }
        return z27Var.a(obj);
    }
}
