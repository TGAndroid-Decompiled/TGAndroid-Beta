package defpackage;
public final class by6 extends xod {
    public final boolean l;
    public final tac m;
    public final rac n;
    public zx6 o;
    public yx6 p;
    public boolean q;
    public boolean r;
    public boolean s;

    public by6(ni0 ni0Var, boolean z) {
        super(ni0Var);
        boolean z2;
        if (z && ni0Var.j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.m = new tac();
        this.n = new rac();
        uac h = ni0Var.h();
        if (h != null) {
            this.o = new zx6(h, null, null);
            this.s = true;
            return;
        }
        this.o = new zx6(new ay6(ni0Var.i()), tac.p, zx6.h);
    }

    @Override
    public final void A(defpackage.uac r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.by6.A(uac):void");
    }

    @Override
    public final void B() {
        if (!this.l) {
            this.q = true;
            y(null, this.k);
        }
    }

    @Override
    public final yx6 c(sb7 sb7Var, re3 re3Var, long j) {
        boolean z;
        yx6 yx6Var = new yx6(sb7Var, re3Var, j);
        if (yx6Var.d == null) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        ni0 ni0Var = this.k;
        yx6Var.d = ni0Var;
        if (this.r) {
            Object obj = sb7Var.a;
            if (this.o.g != null && obj.equals(zx6.h)) {
                obj = this.o.g;
            }
            yx6Var.a(sb7Var.a(obj));
            return yx6Var;
        }
        this.p = yx6Var;
        if (!this.q) {
            this.q = true;
            y(null, ni0Var);
        }
        return yx6Var;
    }

    public final boolean D(long j) {
        yx6 yx6Var = this.p;
        int b = this.o.b(yx6Var.a.a);
        if (b == -1) {
            return false;
        }
        zx6 zx6Var = this.o;
        rac racVar = this.n;
        zx6Var.f(b, racVar, false);
        long j2 = racVar.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        yx6Var.h = j;
        return true;
    }

    @Override
    public final boolean a(g57 g57Var) {
        return this.k.a(g57Var);
    }

    @Override
    public final void o(x57 x57Var) {
        yx6 yx6Var = (yx6) x57Var;
        if (yx6Var.e != null) {
            ni0 ni0Var = yx6Var.d;
            ni0Var.getClass();
            ni0Var.o(yx6Var.e);
        }
        if (x57Var == this.p) {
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
    public final void t(g57 g57Var) {
        gbc gbcVar;
        if (this.s) {
            zx6 zx6Var = this.o;
            uac uacVar = zx6Var.e;
            if (uacVar instanceof gbc) {
                gbcVar = new gbc(((gbc) uacVar).e, g57Var);
            } else {
                gbcVar = new gbc(uacVar, g57Var);
            }
            this.o = new zx6(gbcVar, zx6Var.f, zx6Var.g);
        } else {
            this.o = new zx6(new ay6(g57Var), tac.p, zx6.h);
        }
        this.k.t(g57Var);
    }

    @Override
    public final sb7 z(sb7 sb7Var) {
        Object obj = sb7Var.a;
        Object obj2 = this.o.g;
        if (obj2 != null && obj2.equals(obj)) {
            obj = zx6.h;
        }
        return sb7Var.a(obj);
    }
}
