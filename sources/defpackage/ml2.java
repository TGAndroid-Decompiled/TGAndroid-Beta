package defpackage;

import java.util.ArrayList;
public final class ml2 extends gcd {
    public final ArrayList l;
    public final i0c m;
    public final by6 n;
    public kl2 o;
    public ll2 p;
    public long q;
    public long r;

    public ml2(ny nyVar) {
        super((bi0) nyVar.c);
        this.n = new by6((ay6) nyVar.d);
        this.l = new ArrayList();
        this.m = new i0c();
    }

    @Override
    public final void A(j0c j0cVar) {
        if (this.p != null) {
            return;
        }
        C(j0cVar);
    }

    public final void C(defpackage.j0c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml2.C(j0c):void");
    }

    @Override
    public final boolean a(my6 my6Var) {
        bi0 bi0Var = this.k;
        if (bi0Var.a(my6Var) && bi0Var.i().e.equals(my6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final ez6 c(b57 b57Var, x27 x27Var, long j) {
        jl2 jl2Var = new jl2(this.k.c(b57Var, x27Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(jl2Var);
        return jl2Var;
    }

    @Override
    public final void k() {
        ll2 ll2Var = this.p;
        if (ll2Var == null) {
            super.k();
            return;
        }
        throw ll2Var;
    }

    @Override
    public final void o(ez6 ez6Var) {
        ArrayList arrayList = this.l;
        g5f.p(arrayList.remove(ez6Var));
        this.k.o(((jl2) ez6Var).a);
        if (arrayList.isEmpty() && !this.n.e) {
            kl2 kl2Var = this.o;
            kl2Var.getClass();
            C(kl2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
