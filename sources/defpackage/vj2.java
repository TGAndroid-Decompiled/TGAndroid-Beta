package defpackage;

import java.util.ArrayList;
public final class vj2 extends lcg {
    public final boolean l;
    public final ArrayList m;
    public final yye n;
    public mw6 o;
    public tj2 p;
    public uj2 q;
    public long r;
    public long s;

    public vj2(k44 k44Var) {
        super((li0) k44Var.d);
        this.o = new mw6((lw6) k44Var.e);
        this.l = k44Var.b;
        this.m = new ArrayList();
        this.n = new yye();
    }

    @Override
    public final void A(zye zyeVar) {
        if (this.q != null) {
            return;
        }
        C(zyeVar);
    }

    public final void C(defpackage.zye r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj2.C(zye):void");
    }

    @Override
    public final boolean a(ww6 ww6Var) {
        li0 li0Var = this.k;
        if (li0Var.a(ww6Var)) {
            if (!this.l && !li0Var.i().e.equals(ww6Var.e)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final px6 c(k37 k37Var, oh2 oh2Var, long j) {
        sj2 sj2Var = new sj2(this.k.c(k37Var, oh2Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(sj2Var);
        return sj2Var;
    }

    @Override
    public final void k() {
        uj2 uj2Var = this.q;
        if (uj2Var == null) {
            super.k();
            return;
        }
        throw uj2Var;
    }

    @Override
    public final void o(px6 px6Var) {
        ArrayList arrayList = this.m;
        a7i.q(arrayList.remove(px6Var));
        this.k.o(((sj2) px6Var).a);
        if (arrayList.isEmpty() && !this.o.e) {
            tj2 tj2Var = this.p;
            tj2Var.getClass();
            C(tj2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override
    public final void t(ww6 ww6Var) {
        tj2 tj2Var;
        tj2 tj2Var2;
        long j;
        boolean z = this.l;
        if (z) {
            mw6 mw6Var = this.o;
            this.o = ww6Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (tj2Var2 = this.p) != null && !this.o.e) {
                    long j2 = 0;
                    long j3 = tj2Var2.e.m(0, this.n, 0L).k;
                    if (mw6Var.f) {
                        j = -j3;
                    } else {
                        j = 0;
                    }
                    mw6 mw6Var2 = this.o;
                    if (mw6Var2.f) {
                        j2 = j3;
                    }
                    long j4 = this.r;
                    long j5 = mw6Var2.b;
                    long j6 = (((j + j2) + j5) - mw6Var.b) + j4;
                    this.r = j6;
                    long j7 = mw6Var2.d;
                    long j8 = Long.MIN_VALUE;
                    if (j7 != Long.MIN_VALUE) {
                        j8 = (j6 + j7) - j5;
                    }
                    this.s = j8;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((sj2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        tj2 tj2Var3 = this.p;
        super.t(ww6Var);
        if (z && (tj2Var = this.p) != null && tj2Var == tj2Var3) {
            C(tj2Var.e);
        }
    }
}
