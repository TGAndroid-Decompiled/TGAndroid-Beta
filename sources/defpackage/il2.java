package defpackage;

import java.util.ArrayList;
public final class il2 extends vbd {
    public final ArrayList l;
    public final tzb m;
    public final ix6 n;
    public gl2 o;
    public hl2 p;
    public long q;
    public long r;

    public il2(jy jyVar) {
        super((uh0) jyVar.c);
        this.n = new ix6((hx6) jyVar.d);
        this.l = new ArrayList();
        this.m = new tzb();
    }

    @Override
    public final void A(uzb uzbVar) {
        if (this.p != null) {
            return;
        }
        C(uzbVar);
    }

    public final void C(defpackage.uzb r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il2.C(uzb):void");
    }

    @Override
    public final boolean a(tx6 tx6Var) {
        uh0 uh0Var = this.k;
        if (uh0Var.a(tx6Var) && uh0Var.i().e.equals(tx6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final ly6 c(j47 j47Var, f27 f27Var, long j) {
        fl2 fl2Var = new fl2(this.k.c(j47Var, f27Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(fl2Var);
        return fl2Var;
    }

    @Override
    public final void k() {
        hl2 hl2Var = this.p;
        if (hl2Var == null) {
            super.k();
            return;
        }
        throw hl2Var;
    }

    @Override
    public final void o(ly6 ly6Var) {
        ArrayList arrayList = this.l;
        u4f.p(arrayList.remove(ly6Var));
        this.k.o(((fl2) ly6Var).a);
        if (arrayList.isEmpty() && !this.n.e) {
            gl2 gl2Var = this.o;
            gl2Var.getClass();
            C(gl2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
