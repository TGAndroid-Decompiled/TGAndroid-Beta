package defpackage;
public final class nt6 extends w4g {
    public final boolean l;
    public final cqe m;
    public final aqe n;
    public lt6 o;
    public kt6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public nt6(ri0 ri0Var, boolean z) {
        super(ri0Var);
        boolean z2;
        if (z && ri0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new cqe();
        this.n = new aqe();
        dqe h = ri0Var.h();
        if (h != null) {
            this.o = new lt6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new lt6(new mt6(ri0Var.i()), cqe.p, lt6.h);
    }

    @Override
    public final void A(defpackage.dqe r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt6.A(dqe):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final kt6 c(h77 h77Var, cl2 cl2Var, long j) {
        boolean z;
        kt6 kt6Var = new kt6(h77Var, cl2Var, j);
        if (kt6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        ri0 ri0Var = this.k;
        kt6Var.d = ri0Var;
        if (this.r) {
            Object obj = h77Var.a;
            if (this.o.g != null && obj.equals(lt6.h)) {
                obj = this.o.g;
            }
            kt6Var.a(h77Var.a(obj));
            return kt6Var;
        }
        this.p = kt6Var;
        if (!this.q) {
            this.q = true;
            y(null, ri0Var);
        }
        return kt6Var;
    }

    public final boolean D(long j) {
        kt6 kt6Var = this.p;
        int b = this.o.b(kt6Var.a.a);
        if (b == -1) {
            return false;
        }
        lt6 lt6Var = this.o;
        aqe aqeVar = this.n;
        lt6Var.f(b, aqeVar, false);
        long j2 = aqeVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        kt6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(u07 u07Var) {
        return this.k.a(u07Var);
    }

    @Override
    public final void o(m17 m17Var) {
        kt6 kt6Var = (kt6) m17Var;
        if (kt6Var.e != null) {
            ri0 ri0Var = kt6Var.d;
            ri0Var.getClass();
            ri0Var.o(kt6Var.e);
        }
        if (m17Var == this.p) {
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
    public final void t(u07 u07Var) {
        sqe sqeVar;
        if (this.s) {
            lt6 lt6Var = this.o;
            dqe dqeVar = lt6Var.e;
            if (dqeVar instanceof sqe) {
                sqeVar = new sqe(((sqe) dqeVar).e, u07Var);
            } else {
                sqeVar = new sqe(dqeVar, u07Var);
            }
            this.o = new lt6(sqeVar, lt6Var.f, lt6Var.g);
        } else {
            this.o = new lt6(new mt6(u07Var), cqe.p, lt6.h);
        }
        this.k.t(u07Var);
    }

    @Override
    public final h77 z(h77 h77Var) {
        Object obj = h77Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = lt6.h;
        }
        return h77Var.a(obj);
    }
}
