package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public abstract class lsa extends isa {
    public final ArrayList H;
    public boolean I;
    public final nsa J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public pfb s;
    public final int w;
    public final jsa x;
    public boolean y;

    public lsa(defpackage.nsa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lsa.<init>(nsa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        dc7 dc7Var;
        TL_stories.StoryItem storyItem;
        pfb pfbVar = this.s;
        if (pfbVar == null || i < 0 || i >= pfbVar.i.size() || (dc7Var = (dc7) this.s.i.get(i)) == null || (storyItem = dc7Var.l) == null) {
            return null;
        }
        return fj6.e0(storyItem.date, true);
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
        pfb pfbVar;
        if (!this.h && (pfbVar = this.s) != null) {
            if (pfbVar instanceof jfb) {
                nsa nsaVar = this.J;
                k2d b2 = mk7.w1(nsaVar.k1.getCurrentAccount()).b2(Long.valueOf(nsaVar.c1));
                if (b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < pfbVar.i.size()) {
                dc7 dc7Var = (dc7) this.s.i.get(i);
                pfb pfbVar2 = this.s;
                if (pfbVar2.f > 0) {
                    return true;
                }
                return pfbVar2.m(dc7Var.j1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        lra lraVar;
        lra lraVar2;
        lra lraVar3;
        lra lraVar4;
        pfb pfbVar = this.s;
        if (pfbVar != null && !this.h) {
            nsa nsaVar = this.J;
            boolean z = nsaVar.e1;
            lra[] lraVarArr = nsaVar.b0;
            int[] iArr = nsaVar.f1;
            if ((!z || (nsaVar.d1 && pfbVar.g() > 1)) && this.s.g() > 0 && !nsaVar.z0()) {
                nsaVar.w();
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (lraVarArr != null && (lraVar3 = lraVarArr[0]) != null && (lraVar4 = lraVarArr[1]) != null && lraVar3.h != null && lraVar4.h != null) {
                        nsaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    nsaVar.d1 = z2;
                } else if (nsaVar.d1) {
                    nsaVar.d1 = false;
                    iArr[1] = Math.max(2, apa.q1);
                    if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (lraVar2 = lraVarArr[1]) != null && lraVar.h != null && lraVar2.h != null) {
                        nsaVar.E1(false);
                    }
                }
                nsaVar.e1 = true;
            }
        }
    }

    public final int O() {
        nsa nsaVar = this.J;
        if (this == nsaVar.n) {
            return nsaVar.f1[0];
        }
        return nsaVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((dc7) this.s.i.get(i)).j1()));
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
            nsa nsaVar = this.J;
            if (nsaVar.p0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = mk7.w1(this.s.c).S1().E(nsaVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && ci9Var.f == 19) {
            View view = ci9Var.a;
            if (view instanceof qsa) {
                qsa qsaVar = (qsa) view;
                qsaVar.h0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    wfb wfbVar = (wfb) arrayList.get(i);
                    qsaVar.j0 = false;
                    dc7 dc7Var = wfbVar.O;
                    if (dc7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = wfbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = wfbVar.f;
                        dc7 dc7Var2 = new dc7(this.s.c, tL_storyItem);
                        wfbVar.O = dc7Var2;
                        dc7Var2.m = wfbVar;
                        dc7Var = dc7Var2;
                    }
                    qsaVar.k(O(), dc7Var, false);
                    qsaVar.h0 = true;
                    qsaVar.setReorder(false);
                    qsaVar.j(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    dc7 dc7Var3 = (dc7) this.s.i.get(size);
                    if (dc7Var3 != null && this.s.m(dc7Var3.j1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qsaVar.j0 = z;
                    nsa nsaVar = this.J;
                    if (!nsaVar.p0() && !qsaVar.j0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    qsaVar.setReorder(z2);
                    qsaVar.h = nsaVar.x0();
                    qsaVar.k(O(), dc7Var3, false);
                    if (nsaVar.r1 && dc7Var3 != null) {
                        SparseArray[] sparseArrayArr = nsaVar.S0;
                        if (dc7.E0(dc7Var3.k) == nsaVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(dc7Var3.j1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        qsaVar.j(z3, true);
                    } else {
                        qsaVar.j(false, false);
                    }
                    qsaVar.l(this.y, false);
                    return;
                }
                qsaVar.j0 = false;
                qsaVar.k(O(), null, false);
                qsaVar.h0 = true;
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        ci9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof qsa) {
            ((qsa) view).h0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }
}
