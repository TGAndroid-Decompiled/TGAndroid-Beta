package defpackage;

import java.util.ArrayList;
public final class ml2 extends ocd {
    public final ArrayList l;
    public final n0c m;
    public final ny6 n;
    public kl2 o;
    public ll2 p;
    public long q;
    public long r;

    public ml2(oy oyVar) {
        super((ai0) oyVar.c);
        this.n = new ny6((my6) oyVar.d);
        this.l = new ArrayList();
        this.m = new n0c();
    }

    @Override
    public final void A(o0c o0cVar) {
        if (this.p != null) {
            return;
        }
        C(o0cVar);
    }

    public final void C(defpackage.o0c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml2.C(o0c):void");
    }

    @Override
    public final boolean a(yy6 yy6Var) {
        ai0 ai0Var = this.k;
        if (ai0Var.a(yy6Var) && ai0Var.i().e.equals(yy6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        jl2 jl2Var = new jl2(this.k.c(n57Var, j37Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(qz6 qz6Var) {
        ArrayList arrayList = this.l;
        p5f.p(arrayList.remove(qz6Var));
        this.k.o(((jl2) qz6Var).a);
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
