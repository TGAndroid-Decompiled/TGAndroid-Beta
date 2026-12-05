package defpackage;

import java.util.ArrayList;
public final class dl2 extends pbd {
    public final ArrayList l;
    public final mzb m;
    public final cx6 n;
    public bl2 o;
    public cl2 p;
    public long q;
    public long r;

    public dl2(ey eyVar) {
        super((qh0) eyVar.c);
        this.n = new cx6((bx6) eyVar.d);
        this.l = new ArrayList();
        this.m = new mzb();
    }

    @Override
    public final void A(nzb nzbVar) {
        if (this.p != null) {
            return;
        }
        C(nzbVar);
    }

    public final void C(defpackage.nzb r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl2.C(nzb):void");
    }

    @Override
    public final boolean a(nx6 nx6Var) {
        qh0 qh0Var = this.k;
        if (qh0Var.a(nx6Var) && qh0Var.i().e.equals(nx6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final gy6 c(d47 d47Var, z17 z17Var, long j) {
        al2 al2Var = new al2(this.k.c(d47Var, z17Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(gy6 gy6Var) {
        ArrayList arrayList = this.l;
        q4f.p(arrayList.remove(gy6Var));
        this.k.o(((al2) gy6Var).a);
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
