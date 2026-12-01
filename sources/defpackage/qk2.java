package defpackage;

import java.util.ArrayList;
public final class qk2 extends b9d {
    public final ArrayList l;
    public final bxb m;
    public final yv6 n;
    public ok2 o;
    public pk2 p;
    public long q;
    public long r;

    public qk2(px pxVar) {
        super((ch0) pxVar.c);
        this.n = new yv6((xv6) pxVar.d);
        this.l = new ArrayList();
        this.m = new bxb();
    }

    @Override
    public final void A(cxb cxbVar) {
        if (this.p != null) {
            return;
        }
        C(cxbVar);
    }

    public final void C(defpackage.cxb r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk2.C(cxb):void");
    }

    @Override
    public final boolean a(jw6 jw6Var) {
        ch0 ch0Var = this.k;
        if (ch0Var.a(jw6Var) && ch0Var.i().e.equals(jw6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final cx6 c(z27 z27Var, v07 v07Var, long j) {
        nk2 nk2Var = new nk2(this.k.c(z27Var, v07Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(nk2Var);
        return nk2Var;
    }

    @Override
    public final void k() {
        pk2 pk2Var = this.p;
        if (pk2Var == null) {
            super.k();
            return;
        }
        throw pk2Var;
    }

    @Override
    public final void o(cx6 cx6Var) {
        ArrayList arrayList = this.l;
        x1f.p(arrayList.remove(cx6Var));
        this.k.o(((nk2) cx6Var).a);
        if (arrayList.isEmpty() && !this.n.e) {
            ok2 ok2Var = this.o;
            ok2Var.getClass();
            C(ok2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
