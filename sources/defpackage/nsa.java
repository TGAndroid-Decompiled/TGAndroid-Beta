package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class nsa extends ksa {
    public final ArrayList E;
    public boolean F;
    public final qsa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public ufb s;
    public final int w;
    public final lsa x;
    public boolean y;

    public nsa(defpackage.qsa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.<init>(qsa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        ab7 ab7Var;
        TL_stories.StoryItem storyItem;
        ufb ufbVar = this.s;
        if (ufbVar == null || i < 0 || i >= ufbVar.i.size() || (ab7Var = (ab7) this.s.i.get(i)) == null || (storyItem = ab7Var.l) == null) {
            return null;
        }
        return hi6.e0(storyItem.date, true);
    }

    @Override
    public final void I() {
        int i;
        if (this.h) {
            i = 9;
        } else {
            i = 8;
        }
        this.G.r1(i, true);
    }

    public final boolean M(int i) {
        ufb ufbVar;
        if (!this.h && (ufbVar = this.s) != null) {
            if (ufbVar instanceof ofb) {
                qsa qsaVar = this.G;
                TLRPC.User X1 = lj7.s1(qsaVar.y1.getCurrentAccount()).X1(Long.valueOf(qsaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < ufbVar.i.size()) {
                ab7 ab7Var = (ab7) this.s.i.get(i);
                ufb ufbVar2 = this.s;
                if (ufbVar2.f > 0) {
                    return true;
                }
                return ufbVar2.m(ab7Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        kra kraVar;
        kra kraVar2;
        kra kraVar3;
        kra kraVar4;
        ufb ufbVar = this.s;
        if (ufbVar != null && !this.h) {
            qsa qsaVar = this.G;
            boolean z = qsaVar.o1;
            kra[] kraVarArr = qsaVar.n0;
            int[] iArr = qsaVar.p1;
            if ((!z || (qsaVar.n1 && ufbVar.g() > 1)) && this.s.g() > 0 && !qsaVar.w0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (kraVarArr != null && (kraVar3 = kraVarArr[0]) != null && (kraVar4 = kraVarArr[1]) != null && kraVar3.h != null && kraVar4.h != null) {
                        qsaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    qsaVar.n1 = z2;
                } else if (qsaVar.n1) {
                    qsaVar.n1 = false;
                    iArr[1] = Math.max(2, goa.q1);
                    if (kraVarArr != null && (kraVar = kraVarArr[0]) != null && (kraVar2 = kraVarArr[1]) != null && kraVar.h != null && kraVar2.h != null) {
                        qsaVar.E1(false);
                    }
                }
                qsaVar.o1 = true;
            }
        }
    }

    public final int O() {
        qsa qsaVar = this.G;
        vqa vqaVar = qsaVar.K;
        int[] iArr = qsaVar.p1;
        if (this == vqaVar) {
            return iArr[0];
        }
        if (qsaVar.C1(this) != -1) {
            return iArr[1];
        }
        return qsaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((ab7) this.s.i.get(i)).f1()));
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
        if (!this.s.l() || !this.G.f0()) {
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
            qsa qsaVar = this.G;
            if (qsaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = lj7.s1(this.s.c).O1().E(qsaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && eh9Var.f == 19) {
            View view = eh9Var.a;
            if (view instanceof tsa) {
                tsa tsaVar = (tsa) view;
                tsaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    agb agbVar = (agb) arrayList.get(i);
                    tsaVar.g0 = false;
                    ab7 ab7Var = agbVar.L;
                    if (ab7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = agbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = agbVar.f;
                        ab7 ab7Var2 = new ab7(this.s.c, tL_storyItem);
                        agbVar.L = ab7Var2;
                        ab7Var2.m = agbVar;
                        ab7Var = ab7Var2;
                    }
                    tsaVar.k(O(), ab7Var, false);
                    tsaVar.e0 = true;
                    tsaVar.setReorder(false);
                    tsaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    ab7 ab7Var3 = (ab7) this.s.i.get(size);
                    if (ab7Var3 != null && this.s.m(ab7Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tsaVar.g0 = z;
                    qsa qsaVar = this.G;
                    if (!qsaVar.o0() && !tsaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    tsaVar.setReorder(z2);
                    tsaVar.h = qsaVar.u0();
                    tsaVar.k(O(), ab7Var3, false);
                    if (qsaVar.F1 && ab7Var3 != null) {
                        SparseArray[] sparseArrayArr = qsaVar.c1;
                        if (ab7.B0(ab7Var3.k) == qsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(ab7Var3.f1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        tsaVar.i(z3, true);
                    } else {
                        tsaVar.i(false, false);
                    }
                    tsaVar.l(this.y, false);
                    return;
                }
                tsaVar.g0 = false;
                tsaVar.k(O(), null, false);
                tsaVar.e0 = true;
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        eh9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof tsa) {
            ((tsa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public nsa(qsa qsaVar, Context context, boolean z) {
        this(qsaVar, context, 0, z);
    }
}
