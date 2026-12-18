package defpackage;

import java.util.ArrayList;
public final class bn2 extends xod {
    public final boolean l;
    public final ArrayList m;
    public final tac n;
    public v47 o;
    public zm2 p;
    public an2 q;
    public long r;
    public long s;

    public bn2(w84 w84Var) {
        super((ni0) w84Var.d);
        this.o = new v47((u47) w84Var.e);
        this.l = w84Var.b;
        this.m = new ArrayList();
        this.n = new tac();
    }

    @Override
    public final void A(uac uacVar) {
        if (this.q != null) {
            return;
        }
        C(uacVar);
    }

    public final void C(defpackage.uac r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn2.C(uac):void");
    }

    @Override
    public final boolean a(g57 g57Var) {
        ni0 ni0Var = this.k;
        if (ni0Var.a(g57Var)) {
            if (!this.l && !ni0Var.i().e.equals(g57Var.e)) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        ym2 ym2Var = new ym2(this.k.c(sb7Var, re3Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(ym2Var);
        return ym2Var;
    }

    @Override
    public final void k() {
        an2 an2Var = this.q;
        if (an2Var == null) {
            super.k();
            return;
        }
        throw an2Var;
    }

    @Override
    public final void o(x57 x57Var) {
        ArrayList arrayList = this.m;
        nif.q(arrayList.remove(x57Var));
        this.k.o(((ym2) x57Var).a);
        if (arrayList.isEmpty() && !this.o.e) {
            zm2 zm2Var = this.p;
            zm2Var.getClass();
            C(zm2Var.e);
        }
    }

    @Override
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override
    public final void t(g57 g57Var) {
        zm2 zm2Var;
        zm2 zm2Var2;
        long j;
        boolean z = this.l;
        if (z) {
            v47 v47Var = this.o;
            this.o = g57Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (zm2Var2 = this.p) != null && !this.o.e) {
                    long j2 = 0;
                    long j3 = zm2Var2.e.m(0, this.n, 0L).k;
                    if (v47Var.f) {
                        j = -j3;
                    } else {
                        j = 0;
                    }
                    v47 v47Var2 = this.o;
                    if (v47Var2.f) {
                        j2 = j3;
                    }
                    long j4 = this.r;
                    long j5 = v47Var2.b;
                    long j6 = (((j + j2) + j5) - v47Var.b) + j4;
                    this.r = j6;
                    long j7 = v47Var2.d;
                    long j8 = Long.MIN_VALUE;
                    if (j7 != Long.MIN_VALUE) {
                        j8 = (j6 + j7) - j5;
                    }
                    this.s = j8;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((ym2) arrayList.get(i)).b(this.r, this.s);
                    }
                }
            }
        }
        zm2 zm2Var3 = this.p;
        super.t(g57Var);
        if (z && (zm2Var = this.p) != null && zm2Var == zm2Var3) {
            C(zm2Var.e);
        }
    }
}
