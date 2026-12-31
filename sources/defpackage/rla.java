package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public abstract class rla extends pla {
    public final ArrayList H;
    public boolean I;
    public final tla J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public l8b s;
    public final int w;
    public final qla x;
    public boolean y;

    public rla(defpackage.tla r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rla.<init>(tla, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        z77 z77Var;
        e0d e0dVar;
        l8b l8bVar = this.s;
        if (l8bVar == null || i < 0 || i >= l8bVar.i.size() || (z77Var = (z77) this.s.i.get(i)) == null || (e0dVar = z77Var.l) == null) {
            return null;
        }
        return rf6.e0(e0dVar.date, true);
    }

    @Override
    public final void I() {
        int i;
        if (this.h) {
            i = 9;
        } else {
            i = 8;
        }
        this.J.u1(i, true);
    }

    public final boolean M(int i) {
        l8b l8bVar;
        if (!this.h && (l8bVar = this.s) != null) {
            if (l8bVar instanceof f8b) {
                tla tlaVar = this.J;
                s8d b2 = gg7.w1(tlaVar.k1.getCurrentAccount()).b2(Long.valueOf(tlaVar.c1));
                if (b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < l8bVar.i.size()) {
                z77 z77Var = (z77) this.s.i.get(i);
                l8b l8bVar2 = this.s;
                if (l8bVar2.f > 0) {
                    return true;
                }
                return l8bVar2.m(z77Var.j1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        wka wkaVar;
        wka wkaVar2;
        wka wkaVar3;
        wka wkaVar4;
        l8b l8bVar = this.s;
        if (l8bVar != null && !this.h) {
            tla tlaVar = this.J;
            boolean z = tlaVar.e1;
            wka[] wkaVarArr = tlaVar.b0;
            int[] iArr = tlaVar.f1;
            if ((!z || (tlaVar.d1 && l8bVar.g() > 1)) && this.s.g() > 0 && !tlaVar.z0()) {
                tlaVar.w();
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (wkaVarArr != null && (wkaVar3 = wkaVarArr[0]) != null && (wkaVar4 = wkaVarArr[1]) != null && wkaVar3.h != null && wkaVar4.h != null) {
                        tlaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    tlaVar.d1 = z2;
                } else if (tlaVar.d1) {
                    tlaVar.d1 = false;
                    iArr[1] = Math.max(2, oia.q1);
                    if (wkaVarArr != null && (wkaVar = wkaVarArr[0]) != null && (wkaVar2 = wkaVarArr[1]) != null && wkaVar.h != null && wkaVar2.h != null) {
                        tlaVar.E1(false);
                    }
                }
                tlaVar.e1 = true;
            }
        }
    }

    public final int O() {
        tla tlaVar = this.J;
        if (this == tlaVar.n) {
            return tlaVar.f1[0];
        }
        return tlaVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((z77) this.s.i.get(i)).j1()));
            }
        }
        return arrayList;
    }

    public final void Q() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override
    public final int b() {
        int i = 0;
        if (this.s == null) {
            return 0;
        }
        int size = this.r.size();
        if (!this.s.l() || !this.J.g0()) {
            i = this.s.g();
        }
        return size + i;
    }

    @Override
    public final int d(int i) {
        return 19;
    }

    @Override
    public final int e() {
        return b();
    }

    @Override
    public void f() {
        if (this.s != null) {
            tla tlaVar = this.J;
            if (tlaVar.p0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = gg7.w1(this.s.c).S1().E(tlaVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && rc9Var.f == 19) {
            View view = rc9Var.a;
            if (view instanceof wla) {
                wla wlaVar = (wla) view;
                wlaVar.h0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    s8b s8bVar = (s8b) arrayList.get(i);
                    wlaVar.j0 = false;
                    z77 z77Var = s8bVar.O;
                    if (z77Var == null) {
                        e0d e0dVar = new e0d();
                        long j = s8bVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        e0dVar.messageId = i2;
                        e0dVar.id = i2;
                        e0dVar.attachPath = s8bVar.f;
                        ps0 ps0Var = new ps0(this.s.c, e0dVar, (byte) 9);
                        s8bVar.O = ps0Var;
                        ps0Var.m = s8bVar;
                        z77Var = ps0Var;
                    }
                    wlaVar.k(O(), z77Var, false);
                    wlaVar.h0 = true;
                    wlaVar.setReorder(false);
                    wlaVar.j(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    z77 z77Var2 = (z77) this.s.i.get(size);
                    if (z77Var2 != null && this.s.m(z77Var2.j1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wlaVar.j0 = z;
                    tla tlaVar = this.J;
                    if (!tlaVar.p0() && !wlaVar.j0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    wlaVar.setReorder(z2);
                    wlaVar.h = tlaVar.x0();
                    wlaVar.k(O(), z77Var2, false);
                    if (tlaVar.r1 && z77Var2 != null) {
                        SparseArray[] sparseArrayArr = tlaVar.S0;
                        if (z77.E0(z77Var2.k) == tlaVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(z77Var2.j1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wlaVar.j(z3, true);
                    } else {
                        wlaVar.j(false, false);
                    }
                    wlaVar.l(this.y, false);
                    return;
                }
                wlaVar.j0 = false;
                wlaVar.k(O(), null, false);
                wlaVar.h0 = true;
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        rc9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof wla) {
            ((wla) view).h0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }
}
