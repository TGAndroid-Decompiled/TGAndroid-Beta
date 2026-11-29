package defpackage;
public final class ln6 extends s6d {
    public final boolean l;
    public final bvb m;
    public final zub n;
    public jn6 o;
    public in6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public ln6(sh0 sh0Var, boolean z) {
        super(sh0Var);
        boolean z2;
        if (z && sh0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new bvb();
        this.n = new zub();
        cvb h = sh0Var.h();
        if (h != null) {
            this.o = new jn6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new jn6(new kn6(sh0Var.i()), bvb.p, jn6.h);
    }

    @Override
    public final void A(defpackage.cvb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln6.A(cvb):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final in6 c(s17 s17Var, oz6 oz6Var, long j) {
        boolean z;
        in6 in6Var = new in6(s17Var, oz6Var, j);
        if (in6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        sh0 sh0Var = this.k;
        in6Var.d = sh0Var;
        if (this.r) {
            Object obj = s17Var.a;
            if (this.o.g != null && obj.equals(jn6.h)) {
                obj = this.o.g;
            }
            in6Var.b(s17Var.a(obj));
            return in6Var;
        }
        this.p = in6Var;
        if (!this.q) {
            this.q = true;
            y(null, sh0Var);
        }
        return in6Var;
    }

    public final boolean D(long j) {
        in6 in6Var = this.p;
        int b = this.o.b(in6Var.a.a);
        if (b == -1) {
            return false;
        }
        jn6 jn6Var = this.o;
        zub zubVar = this.n;
        jn6Var.f(b, zubVar, false);
        long j2 = zubVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        in6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(dv6 dv6Var) {
        return this.k.a(dv6Var);
    }

    @Override
    public final void o(vv6 vv6Var) {
        in6 in6Var = (in6) vv6Var;
        if (in6Var.e != null) {
            sh0 sh0Var = in6Var.d;
            sh0Var.getClass();
            sh0Var.o(in6Var.e);
        }
        if (vv6Var == this.p) {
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
    public final void t(dv6 dv6Var) {
        nvb nvbVar;
        if (this.s) {
            jn6 jn6Var = this.o;
            cvb cvbVar = jn6Var.e;
            if (cvbVar instanceof nvb) {
                nvbVar = new nvb(((nvb) cvbVar).e, dv6Var);
            } else {
                nvbVar = new nvb(cvbVar, dv6Var);
            }
            this.o = new jn6(nvbVar, jn6Var.f, jn6Var.g);
        } else {
            this.o = new jn6(new kn6(dv6Var), bvb.p, jn6.h);
        }
        this.k.t(dv6Var);
    }

    @Override
    public final s17 z(s17 s17Var) {
        Object obj = s17Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = jn6.h;
        }
        return s17Var.a(obj);
    }
}
