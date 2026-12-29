package defpackage;

import java.util.ArrayList;
public final class il2 extends w4g {
    public final boolean l;
    public final ArrayList m;
    public final cqe n;
    public j07 o;
    public gl2 p;
    public hl2 q;
    public long r;
    public long s;

    public il2(i64 i64Var) {
        super((ri0) i64Var.d);
        this.o = new j07((i07) i64Var.e);
        this.l = i64Var.b;
        this.m = new ArrayList();
        this.n = new cqe();
    }

    @Override
    public final void A(dqe dqeVar) {
        if (this.q != null) {
            return;
        }
        C(dqeVar);
    }

    public final void C(defpackage.dqe r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il2.C(dqe):void");
    }

    @Override
    public final boolean a(u07 u07Var) {
        ri0 ri0Var = this.k;
        if (ri0Var.a(u07Var)) {
            if (!this.l && !ri0Var.i().e.equals(u07Var.e)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final m17 c(h77 h77Var, cl2 cl2Var, long j) {
        fl2 fl2Var = new fl2(this.k.c(h77Var, cl2Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(fl2Var);
        return fl2Var;
    }

    @Override
    public final void k() {
        hl2 hl2Var = this.q;
        if (hl2Var == null) {
            super.k();
            return;
        }
        throw hl2Var;
    }

    @Override
    public final void o(m17 m17Var) {
        ArrayList arrayList = this.m;
        wyh.q(arrayList.remove(m17Var));
        this.k.o(((fl2) m17Var).a);
        if (arrayList.isEmpty() && !this.o.e) {
            gl2 gl2Var = this.p;
            gl2Var.getClass();
            C(gl2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override
    public final void t(u07 u07Var) {
        gl2 gl2Var;
        gl2 gl2Var2;
        long j;
        boolean z = this.l;
        if (z) {
            j07 j07Var = this.o;
            this.o = u07Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (gl2Var2 = this.p) != null && !this.o.e) {
                    long j2 = 0;
                    long j3 = gl2Var2.e.m(0, this.n, 0L).k;
                    if (j07Var.f) {
                        j = -j3;
                    } else {
                        j = 0;
                    }
                    j07 j07Var2 = this.o;
                    if (j07Var2.f) {
                        j2 = j3;
                    }
                    long j4 = this.r;
                    long j5 = j07Var2.b;
                    long j6 = (((j + j2) + j5) - j07Var.b) + j4;
                    this.r = j6;
                    long j7 = j07Var2.d;
                    long j8 = Long.MIN_VALUE;
                    if (j7 != Long.MIN_VALUE) {
                        j8 = (j6 + j7) - j5;
                    }
                    this.s = j8;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((fl2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        gl2 gl2Var3 = this.p;
        super.t(u07Var);
        if (z && (gl2Var = this.p) != null && gl2Var == gl2Var3) {
            C(gl2Var.e);
        }
    }
}
