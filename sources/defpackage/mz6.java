package defpackage;
public final class mz6 extends mrd {
    public final boolean l;
    public final vcc m;
    public final tcc n;
    public kz6 o;
    public jz6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public mz6(nj0 nj0Var, boolean z) {
        super(nj0Var);
        boolean z2;
        if (z && nj0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new vcc();
        this.n = new tcc();
        wcc h = nj0Var.h();
        if (h != null) {
            this.o = new kz6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new kz6(new lz6(nj0Var.i()), vcc.p, kz6.h);
    }

    @Override
    public final void A(defpackage.wcc r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz6.A(wcc):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final jz6 c(fd7 fd7Var, b73 b73Var, long j) {
        boolean z;
        jz6 jz6Var = new jz6(fd7Var, b73Var, j);
        if (jz6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        nj0 nj0Var = this.k;
        jz6Var.d = nj0Var;
        if (this.r) {
            Object obj = fd7Var.a;
            if (this.o.g != null && obj.equals(kz6.h)) {
                obj = this.o.g;
            }
            jz6Var.a(fd7Var.a(obj));
            return jz6Var;
        }
        this.p = jz6Var;
        if (!this.q) {
            this.q = true;
            y(null, nj0Var);
        }
        return jz6Var;
    }

    public final boolean D(long j) {
        jz6 jz6Var = this.p;
        int b = this.o.b(jz6Var.a.a);
        if (b == -1) {
            return false;
        }
        kz6 kz6Var = this.o;
        tcc tccVar = this.n;
        kz6Var.f(b, tccVar, false);
        long j2 = tccVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        jz6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(s67 s67Var) {
        return this.k.a(s67Var);
    }

    @Override
    public final void o(j77 j77Var) {
        jz6 jz6Var = (jz6) j77Var;
        if (jz6Var.e != null) {
            nj0 nj0Var = jz6Var.d;
            nj0Var.getClass();
            nj0Var.o(jz6Var.e);
        }
        if (j77Var == this.p) {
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
    public final void t(s67 s67Var) {
        ldc ldcVar;
        if (this.s) {
            kz6 kz6Var = this.o;
            wcc wccVar = kz6Var.e;
            if (wccVar instanceof ldc) {
                ldcVar = new ldc(((ldc) wccVar).e, s67Var);
            } else {
                ldcVar = new ldc(wccVar, s67Var);
            }
            this.o = new kz6(ldcVar, kz6Var.f, kz6Var.g);
        } else {
            this.o = new kz6(new lz6(s67Var), vcc.p, kz6.h);
        }
        this.k.t(s67Var);
    }

    @Override
    public final fd7 z(fd7 fd7Var) {
        Object obj = fd7Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = kz6.h;
        }
        return fd7Var.a(obj);
    }
}
