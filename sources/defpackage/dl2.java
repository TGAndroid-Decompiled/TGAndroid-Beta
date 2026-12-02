package defpackage;

import java.util.ArrayList;
public final class dl2 extends bad {
    public final ArrayList l;
    public final wxb m;
    public final rw6 n;
    public bl2 o;
    public cl2 p;
    public long q;
    public long r;

    public dl2(dy dyVar) {
        super((ph0) dyVar.c);
        this.n = new rw6((qw6) dyVar.d);
        this.l = new ArrayList();
        this.m = new wxb();
    }

    @Override
    public final void A(xxb xxbVar) {
        if (this.p != null) {
            return;
        }
        C(xxbVar);
    }

    public final void C(defpackage.xxb r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl2.C(xxb):void");
    }

    @Override
    public final boolean a(cx6 cx6Var) {
        ph0 ph0Var = this.k;
        if (ph0Var.a(cx6Var) && ph0Var.i().e.equals(cx6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final ux6 c(s37 s37Var, o17 o17Var, long j) {
        al2 al2Var = new al2(this.k.c(s37Var, o17Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(ux6 ux6Var) {
        ArrayList arrayList = this.l;
        w2f.p(arrayList.remove(ux6Var));
        this.k.o(((al2) ux6Var).a);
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
