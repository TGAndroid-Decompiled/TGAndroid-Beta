package defpackage;

import java.util.ArrayList;
public final class eo2 extends mrd {
    public final boolean l;
    public final ArrayList m;
    public final vcc n;
    public h67 o;
    public co2 p;
    public do2 q;
    public long r;
    public long s;

    public eo2(da4 da4Var) {
        super((nj0) da4Var.d);
        this.o = new h67((g67) da4Var.e);
        this.l = da4Var.b;
        this.m = new ArrayList();
        this.n = new vcc();
    }

    @Override
    public final void A(wcc wccVar) {
        if (this.q != null) {
            return;
        }
        C(wccVar);
    }

    public final void C(defpackage.wcc r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo2.C(wcc):void");
    }

    @Override
    public final boolean a(s67 s67Var) {
        nj0 nj0Var = this.k;
        if (nj0Var.a(s67Var)) {
            if (!this.l && !nj0Var.i().e.equals(s67Var.e)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final j77 c(fd7 fd7Var, b73 b73Var, long j) {
        bo2 bo2Var = new bo2(this.k.c(fd7Var, b73Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(bo2Var);
        return bo2Var;
    }

    @Override
    public final void k() {
        do2 do2Var = this.q;
        if (do2Var == null) {
            super.k();
            return;
        }
        throw do2Var;
    }

    @Override
    public final void o(j77 j77Var) {
        ArrayList arrayList = this.m;
        alf.q(arrayList.remove(j77Var));
        this.k.o(((bo2) j77Var).a);
        if (arrayList.isEmpty() && !this.o.e) {
            co2 co2Var = this.p;
            co2Var.getClass();
            C(co2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override
    public final void t(s67 s67Var) {
        co2 co2Var;
        co2 co2Var2;
        long j;
        boolean z = this.l;
        if (z) {
            h67 h67Var = this.o;
            this.o = s67Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (co2Var2 = this.p) != null && !this.o.e) {
                    long j2 = 0;
                    long j3 = co2Var2.e.m(0, this.n, 0L).k;
                    if (h67Var.f) {
                        j = -j3;
                    } else {
                        j = 0;
                    }
                    h67 h67Var2 = this.o;
                    if (h67Var2.f) {
                        j2 = j3;
                    }
                    long j4 = this.r;
                    long j5 = h67Var2.b;
                    long j6 = (((j + j2) + j5) - h67Var.b) + j4;
                    this.r = j6;
                    long j7 = h67Var2.d;
                    long j8 = Long.MIN_VALUE;
                    if (j7 != Long.MIN_VALUE) {
                        j8 = (j6 + j7) - j5;
                    }
                    this.s = j8;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((bo2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        co2 co2Var3 = this.p;
        super.t(s67Var);
        if (z && (co2Var = this.p) != null && co2Var == co2Var3) {
            C(co2Var.e);
        }
    }
}
