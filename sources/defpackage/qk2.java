package defpackage;

import java.util.ArrayList;
public final class qk2 extends c9d {
    public final ArrayList l;
    public final dxb m;
    public final xv6 n;
    public ok2 o;
    public pk2 p;
    public long q;
    public long r;

    public qk2(px pxVar) {
        super((ch0) pxVar.c);
        this.n = new xv6((wv6) pxVar.d);
        this.l = new ArrayList();
        this.m = new dxb();
    }

    @Override
    public final void A(exb exbVar) {
        if (this.p != null) {
            return;
        }
        C(exbVar);
    }

    public final void C(defpackage.exb r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk2.C(exb):void");
    }

    @Override
    public final boolean a(iw6 iw6Var) {
        ch0 ch0Var = this.k;
        if (ch0Var.a(iw6Var) && ch0Var.i().e.equals(iw6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        nk2 nk2Var = new nk2(this.k.c(y27Var, u07Var, j), !this.n.g, this.q, this.r, 0);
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
    public final void o(bx6 bx6Var) {
        ArrayList arrayList = this.l;
        y1f.p(arrayList.remove(bx6Var));
        this.k.o(((nk2) bx6Var).a);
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
