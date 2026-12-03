package defpackage;

import java.util.ArrayList;
public final class el2 extends aad {
    public final ArrayList l;
    public final vxb m;
    public final sw6 n;
    public cl2 o;
    public dl2 p;
    public long q;
    public long r;

    public el2(ey eyVar) {
        super((qh0) eyVar.c);
        this.n = new sw6((rw6) eyVar.d);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el2.C(wxb):void");
    }

    @Override
    public final boolean a(dx6 dx6Var) {
        qh0 qh0Var = this.k;
        if (qh0Var.a(dx6Var) && qh0Var.i().e.equals(dx6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final vx6 c(t37 t37Var, p17 p17Var, long j) {
        bl2 bl2Var = new bl2(this.k.c(t37Var, p17Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(bl2Var);
        return bl2Var;
    }

    @Override
    public final void k() {
        dl2 dl2Var = this.p;
        if (dl2Var == null) {
            super.k();
            return;
        }
        throw dl2Var;
    }

    @Override
    public final void o(vx6 vx6Var) {
        ArrayList arrayList = this.l;
        v2f.p(arrayList.remove(vx6Var));
        this.k.o(((bl2) vx6Var).a);
        if (arrayList.isEmpty() && !this.n.e) {
            cl2 cl2Var = this.o;
            cl2Var.getClass();
            C(cl2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
