package defpackage;
public final class sp6 extends lcg {
    public final boolean l;
    public final yye m;
    public final wye n;
    public qp6 o;
    public pp6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public sp6(li0 li0Var, boolean z) {
        super(li0Var);
        boolean z2;
        if (z && li0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new yye();
        this.n = new wye();
        zye h = li0Var.h();
        if (h != null) {
            this.o = new qp6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new qp6(new rp6(li0Var.i()), yye.p, qp6.h);
    }

    @Override
    public final void A(defpackage.zye r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sp6.A(zye):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final pp6 c(k37 k37Var, oh2 oh2Var, long j) {
        boolean z;
        pp6 pp6Var = new pp6(k37Var, oh2Var, j);
        if (pp6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        li0 li0Var = this.k;
        pp6Var.d = li0Var;
        if (this.r) {
            Object obj = k37Var.a;
            if (this.o.g != null && obj.equals(qp6.h)) {
                obj = this.o.g;
            }
            pp6Var.a(k37Var.a(obj));
            return pp6Var;
        }
        this.p = pp6Var;
        if (!this.q) {
            this.q = true;
            y(null, li0Var);
        }
        return pp6Var;
    }

    public final boolean D(long j) {
        pp6 pp6Var = this.p;
        int b = this.o.b(pp6Var.a.a);
        if (b == -1) {
            return false;
        }
        qp6 qp6Var = this.o;
        wye wyeVar = this.n;
        qp6Var.f(b, wyeVar, false);
        long j2 = wyeVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        pp6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(ww6 ww6Var) {
        return this.k.a(ww6Var);
    }

    @Override
    public final void o(px6 px6Var) {
        pp6 pp6Var = (pp6) px6Var;
        if (pp6Var.e != null) {
            li0 li0Var = pp6Var.d;
            li0Var.getClass();
            li0Var.o(pp6Var.e);
        }
        if (px6Var == this.p) {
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
    public final void t(ww6 ww6Var) {
        pze pzeVar;
        if (this.s) {
            qp6 qp6Var = this.o;
            zye zyeVar = qp6Var.e;
            if (zyeVar instanceof pze) {
                pzeVar = new pze(((pze) zyeVar).e, ww6Var);
            } else {
                pzeVar = new pze(zyeVar, ww6Var);
            }
            this.o = new qp6(pzeVar, qp6Var.f, qp6Var.g);
        } else {
            this.o = new qp6(new rp6(ww6Var), yye.p, qp6.h);
        }
        this.k.t(ww6Var);
    }

    @Override
    public final k37 z(k37 k37Var) {
        Object obj = k37Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = qp6.h;
        }
        return k37Var.a(obj);
    }
}
