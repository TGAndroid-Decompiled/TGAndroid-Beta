package defpackage;

import java.util.ArrayList;
public final class dl2 extends aad {
    public final ArrayList l;
    public final vxb m;
    public final qw6 n;
    public bl2 o;
    public cl2 p;
    public long q;
    public long r;

    public dl2(dy dyVar) {
        super((ph0) dyVar.c);
        this.n = new qw6((pw6) dyVar.d);
        this.l = new ArrayList();
        this.m = new vxb();
    }

    @Override
    public final void A(wxb wxbVar) {
        if (this.p != null) {
            return;
        }
        C(wxbVar);
    }

    public final void C(defpackage.wxb r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl2.C(wxb):void");
    }

    @Override
    public final boolean a(bx6 bx6Var) {
        ph0 ph0Var = this.k;
        if (ph0Var.a(bx6Var) && ph0Var.i().e.equals(bx6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        al2 al2Var = new al2(this.k.c(r37Var, n17Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(al2Var);
        return al2Var;
    }

    @Override
    public final void k() {
        cl2 cl2Var = this.p;
        if (cl2Var == null) {
            super.k();
            return;
        }
        throw cl2Var;
    }

    @Override
    public final void o(tx6 tx6Var) {
        ArrayList arrayList = this.l;
        v2f.p(arrayList.remove(tx6Var));
        this.k.o(((al2) tx6Var).a);
        if (arrayList.isEmpty() && !this.n.e) {
            bl2 bl2Var = this.o;
            bl2Var.getClass();
            C(bl2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
