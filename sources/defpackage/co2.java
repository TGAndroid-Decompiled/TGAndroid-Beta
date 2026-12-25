package defpackage;

import java.util.ArrayList;
public final class co2 extends dqd {
    public final boolean l;
    public final ArrayList m;
    public final kbc n;
    public s57 o;
    public ao2 p;
    public bo2 q;
    public long r;
    public long s;

    public co2(ba4 ba4Var) {
        super((nj0) ba4Var.d);
        this.o = new s57((r57) ba4Var.e);
        this.l = ba4Var.b;
        this.m = new ArrayList();
        this.n = new kbc();
    }

    @Override
    public final void A(lbc lbcVar) {
        if (this.q != null) {
            return;
        }
        C(lbcVar);
    }

    public final void C(defpackage.lbc r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co2.C(lbc):void");
    }

    @Override
    public final boolean a(d67 d67Var) {
        nj0 nj0Var = this.k;
        if (nj0Var.a(d67Var)) {
            if (!this.l && !nj0Var.i().e.equals(d67Var.e)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final u67 c(qc7 qc7Var, z63 z63Var, long j) {
        zn2 zn2Var = new zn2(this.k.c(qc7Var, z63Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(zn2Var);
        return zn2Var;
    }

    @Override
    public final void k() {
        bo2 bo2Var = this.q;
        if (bo2Var == null) {
            super.k();
            return;
        }
        throw bo2Var;
    }

    @Override
    public final void o(u67 u67Var) {
        ArrayList arrayList = this.m;
        tjf.q(arrayList.remove(u67Var));
        this.k.o(((zn2) u67Var).a);
        if (arrayList.isEmpty() && !this.o.e) {
            ao2 ao2Var = this.p;
            ao2Var.getClass();
            C(ao2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override
    public final void t(d67 d67Var) {
        ao2 ao2Var;
        ao2 ao2Var2;
        long j;
        boolean z = this.l;
        if (z) {
            s57 s57Var = this.o;
            this.o = d67Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (ao2Var2 = this.p) != null && !this.o.e) {
                    long j2 = 0;
                    long j3 = ao2Var2.e.m(0, this.n, 0L).k;
                    if (s57Var.f) {
                        j = -j3;
                    } else {
                        j = 0;
                    }
                    s57 s57Var2 = this.o;
                    if (s57Var2.f) {
                        j2 = j3;
                    }
                    long j4 = this.r;
                    long j5 = s57Var2.b;
                    long j6 = (((j + j2) + j5) - s57Var.b) + j4;
                    this.r = j6;
                    long j7 = s57Var2.d;
                    long j8 = Long.MIN_VALUE;
                    if (j7 != Long.MIN_VALUE) {
                        j8 = (j6 + j7) - j5;
                    }
                    this.s = j8;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((zn2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        ao2 ao2Var3 = this.p;
        super.t(d67Var);
        if (z && (ao2Var = this.p) != null && ao2Var == ao2Var3) {
            C(ao2Var.e);
        }
    }
}
