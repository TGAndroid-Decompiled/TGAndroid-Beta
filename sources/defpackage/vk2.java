package defpackage;

import java.util.ArrayList;
public final class vk2 extends s6d {
    public final ArrayList l;
    public final bvb m;
    public final su6 n;
    public tk2 o;
    public uk2 p;
    public long q;
    public long r;

    public vk2(ry ryVar) {
        super((sh0) ryVar.c);
        this.n = new su6((ru6) ryVar.d);
        this.l = new ArrayList();
        this.m = new bvb();
    }

    @Override
    public final void A(cvb cvbVar) {
        if (this.p != null) {
            return;
        }
        C(cvbVar);
    }

    public final void C(defpackage.cvb r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk2.C(cvb):void");
    }

    @Override
    public final boolean a(dv6 dv6Var) {
        sh0 sh0Var = this.k;
        if (sh0Var.a(dv6Var) && sh0Var.i().e.equals(dv6Var.e)) {
            return true;
        }
        return false;
    }

    @Override
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        sk2 sk2Var = new sk2(this.k.c(s17Var, oz6Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(sk2Var);
        return sk2Var;
    }

    @Override
    public final void k() {
        uk2 uk2Var = this.p;
        if (uk2Var == null) {
            super.k();
            return;
        }
        throw uk2Var;
    }

    @Override
    public final void o(vv6 vv6Var) {
        ArrayList arrayList = this.l;
        kze.p(arrayList.remove(vv6Var));
        this.k.o(((sk2) vv6Var).a);
        if (arrayList.isEmpty() && !this.n.e) {
            tk2 tk2Var = this.o;
            tk2Var.getClass();
            C(tk2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
