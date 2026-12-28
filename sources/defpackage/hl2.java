package defpackage;

import java.util.ArrayList;
public final class hl2 extends b1g {
    public final boolean l;
    public final ArrayList m;
    public final bne n;
    public cz6 o;
    public fl2 p;
    public gl2 q;
    public long r;
    public long s;

    public hl2(h64 h64Var) {
        super((ri0) h64Var.d);
        this.o = new cz6((bz6) h64Var.e);
        this.l = h64Var.b;
        this.m = new ArrayList();
        this.n = new bne();
    }

    @Override
    public final void A(cne cneVar) {
        if (this.q != null) {
            return;
        }
        C(cneVar);
    }

    public final void C(defpackage.cne r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl2.C(cne):void");
    }

    @Override
    public final boolean a(nz6 nz6Var) {
        ri0 ri0Var = this.k;
        if (ri0Var.a(nz6Var)) {
            if (!this.l && !ri0Var.i().e.equals(nz6Var.e)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final f07 c(a67 a67Var, bl2 bl2Var, long j) {
        el2 el2Var = new el2(this.k.c(a67Var, bl2Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(el2Var);
        return el2Var;
    }

    @Override
    public final void k() {
        gl2 gl2Var = this.q;
        if (gl2Var == null) {
            super.k();
            return;
        }
        throw gl2Var;
    }

    @Override
    public final void o(f07 f07Var) {
        ArrayList arrayList = this.m;
        evh.q(arrayList.remove(f07Var));
        this.k.o(((el2) f07Var).a);
        if (arrayList.isEmpty() && !this.o.e) {
            fl2 fl2Var = this.p;
            fl2Var.getClass();
            C(fl2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override
    public final void t(nz6 nz6Var) {
        fl2 fl2Var;
        fl2 fl2Var2;
        long j;
        boolean z = this.l;
        if (z) {
            cz6 cz6Var = this.o;
            this.o = nz6Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (fl2Var2 = this.p) != null && !this.o.e) {
                    long j2 = 0;
                    long j3 = fl2Var2.e.m(0, this.n, 0L).k;
                    if (cz6Var.f) {
                        j = -j3;
                    } else {
                        j = 0;
                    }
                    cz6 cz6Var2 = this.o;
                    if (cz6Var2.f) {
                        j2 = j3;
                    }
                    long j4 = this.r;
                    long j5 = cz6Var2.b;
                    long j6 = (((j + j2) + j5) - cz6Var.b) + j4;
                    this.r = j6;
                    long j7 = cz6Var2.d;
                    long j8 = Long.MIN_VALUE;
                    if (j7 != Long.MIN_VALUE) {
                        j8 = (j6 + j7) - j5;
                    }
                    this.s = j8;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((el2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        fl2 fl2Var3 = this.p;
        super.t(nz6Var);
        if (z && (fl2Var = this.p) != null && fl2Var == fl2Var3) {
            C(fl2Var.e);
        }
    }
}
