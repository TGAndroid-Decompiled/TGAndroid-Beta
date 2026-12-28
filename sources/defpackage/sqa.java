package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public abstract class sqa extends pqa {
    public final ArrayList H;
    public boolean I;
    public final uqa J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public wdb s;
    public final int w;
    public final qqa x;
    public boolean y;

    public sqa(defpackage.uqa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqa.<init>(uqa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        xa7 xa7Var;
        TL_stories.StoryItem storyItem;
        wdb wdbVar = this.s;
        if (wdbVar == null || i < 0 || i >= wdbVar.i.size() || (xa7Var = (xa7) this.s.i.get(i)) == null || (storyItem = xa7Var.l) == null) {
            return null;
        }
        return ki6.e0(storyItem.date, true);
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
        wdb wdbVar;
        if (!this.h && (wdbVar = this.s) != null) {
            if (wdbVar instanceof qdb) {
                uqa uqaVar = this.J;
                qzc b2 = gj7.w1(uqaVar.k1.getCurrentAccount()).b2(Long.valueOf(uqaVar.c1));
                if (b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < wdbVar.i.size()) {
                xa7 xa7Var = (xa7) this.s.i.get(i);
                wdb wdbVar2 = this.s;
                if (wdbVar2.f > 0) {
                    return true;
                }
                return wdbVar2.m(xa7Var.j1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        spa spaVar;
        spa spaVar2;
        spa spaVar3;
        spa spaVar4;
        wdb wdbVar = this.s;
        if (wdbVar != null && !this.h) {
            uqa uqaVar = this.J;
            boolean z = uqaVar.e1;
            spa[] spaVarArr = uqaVar.b0;
            int[] iArr = uqaVar.f1;
            if ((!z || (uqaVar.d1 && wdbVar.g() > 1)) && this.s.g() > 0 && !uqaVar.z0()) {
                uqaVar.w();
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (spaVarArr != null && (spaVar3 = spaVarArr[0]) != null && (spaVar4 = spaVarArr[1]) != null && spaVar3.h != null && spaVar4.h != null) {
                        uqaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    uqaVar.d1 = z2;
                } else if (uqaVar.d1) {
                    uqaVar.d1 = false;
                    iArr[1] = Math.max(2, fna.q1);
                    if (spaVarArr != null && (spaVar = spaVarArr[0]) != null && (spaVar2 = spaVarArr[1]) != null && spaVar.h != null && spaVar2.h != null) {
                        uqaVar.E1(false);
                    }
                }
                uqaVar.e1 = true;
            }
        }
    }

    public final int O() {
        uqa uqaVar = this.J;
        if (this == uqaVar.n) {
            return uqaVar.f1[0];
        }
        return uqaVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((xa7) this.s.i.get(i)).j1()));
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
            uqa uqaVar = this.J;
            if (uqaVar.p0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = gj7.w1(this.s.c).S1().E(uqaVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && kg9Var.f == 19) {
            View view = kg9Var.a;
            if (view instanceof xqa) {
                xqa xqaVar = (xqa) view;
                xqaVar.h0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    ceb cebVar = (ceb) arrayList.get(i);
                    xqaVar.j0 = false;
                    xa7 xa7Var = cebVar.O;
                    if (xa7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = cebVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = cebVar.f;
                        xa7 xa7Var2 = new xa7(this.s.c, tL_storyItem);
                        cebVar.O = xa7Var2;
                        xa7Var2.m = cebVar;
                        xa7Var = xa7Var2;
                    }
                    xqaVar.k(O(), xa7Var, false);
                    xqaVar.h0 = true;
                    xqaVar.setReorder(false);
                    xqaVar.j(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    xa7 xa7Var3 = (xa7) this.s.i.get(size);
                    if (xa7Var3 != null && this.s.m(xa7Var3.j1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xqaVar.j0 = z;
                    uqa uqaVar = this.J;
                    if (!uqaVar.p0() && !xqaVar.j0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    xqaVar.setReorder(z2);
                    xqaVar.h = uqaVar.x0();
                    xqaVar.k(O(), xa7Var3, false);
                    if (uqaVar.r1 && xa7Var3 != null) {
                        SparseArray[] sparseArrayArr = uqaVar.S0;
                        if (xa7.E0(xa7Var3.k) == uqaVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(xa7Var3.j1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        xqaVar.j(z3, true);
                    } else {
                        xqaVar.j(false, false);
                    }
                    xqaVar.l(this.y, false);
                    return;
                }
                xqaVar.j0 = false;
                xqaVar.k(O(), null, false);
                xqaVar.h0 = true;
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        kg9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof xqa) {
            ((xqa) view).h0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }
}
