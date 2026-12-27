package defpackage;
public final class ez6 extends raf {
    public final boolean l;
    public final zvd m;
    public final xvd n;
    public cz6 o;
    public bz6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public ez6(kj0 kj0Var, boolean z) {
        super(kj0Var);
        boolean z2;
        if (z && kj0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new zvd();
        this.n = new xvd();
        awd h = kj0Var.h();
        if (h != null) {
            this.o = new cz6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new cz6(new dz6(kj0Var.i()), zvd.p, cz6.h);
    }

    @Override
    public final void A(defpackage.awd r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez6.A(awd):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final bz6 c(xc7 xc7Var, t63 t63Var, long j) {
        boolean z;
        bz6 bz6Var = new bz6(xc7Var, t63Var, j);
        if (bz6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        kj0 kj0Var = this.k;
        bz6Var.d = kj0Var;
        if (this.r) {
            Object obj = xc7Var.a;
            if (this.o.g != null && obj.equals(cz6.h)) {
                obj = this.o.g;
            }
            bz6Var.a(xc7Var.a(obj));
            return bz6Var;
        }
        this.p = bz6Var;
        if (!this.q) {
            this.q = true;
            y(null, kj0Var);
        }
        return bz6Var;
    }

    public final boolean D(long j) {
        bz6 bz6Var = this.p;
        int b = this.o.b(bz6Var.a.a);
        if (b == -1) {
            return false;
        }
        cz6 cz6Var = this.o;
        xvd xvdVar = this.n;
        cz6Var.f(b, xvdVar, false);
        long j2 = xvdVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        bz6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(l67 l67Var) {
        return this.k.a(l67Var);
    }

    @Override
    public final void o(c77 c77Var) {
        bz6 bz6Var = (bz6) c77Var;
        if (bz6Var.e != null) {
            kj0 kj0Var = bz6Var.d;
            kj0Var.getClass();
            kj0Var.o(bz6Var.e);
        }
        if (c77Var == this.p) {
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
    public final void t(l67 l67Var) {
        pwd pwdVar;
        if (this.s) {
            cz6 cz6Var = this.o;
            awd awdVar = cz6Var.e;
            if (awdVar instanceof pwd) {
                pwdVar = new pwd(((pwd) awdVar).e, l67Var);
            } else {
                pwdVar = new pwd(awdVar, l67Var);
            }
            this.o = new cz6(pwdVar, cz6Var.f, cz6Var.g);
        } else {
            this.o = new cz6(new dz6(l67Var), zvd.p, cz6.h);
        }
        this.k.t(l67Var);
    }

    @Override
    public final xc7 z(xc7 xc7Var) {
        Object obj = xc7Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = cz6.h;
        }
        return xc7Var.a(obj);
    }
}
