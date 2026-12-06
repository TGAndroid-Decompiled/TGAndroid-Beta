package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class lqa extends iqa {
    public final ArrayList E;
    public boolean F;
    public final oqa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public odb s;
    public final int w;
    public final jqa x;
    public boolean y;

    public lqa(defpackage.oqa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lqa.<init>(oqa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        k97 k97Var;
        TL_stories.StoryItem storyItem;
        odb odbVar = this.s;
        if (odbVar == null || i < 0 || i >= odbVar.i.size() || (k97Var = (k97) this.s.i.get(i)) == null || (storyItem = k97Var.l) == null) {
            return null;
        }
        return fg6.e0(storyItem.date, true);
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
        odb odbVar;
        if (!this.h && (odbVar = this.s) != null) {
            if (odbVar instanceof idb) {
                oqa oqaVar = this.G;
                TLRPC.User X1 = qh7.s1(oqaVar.y1.getCurrentAccount()).X1(Long.valueOf(oqaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < odbVar.i.size()) {
                k97 k97Var = (k97) this.s.i.get(i);
                odb odbVar2 = this.s;
                if (odbVar2.f > 0) {
                    return true;
                }
                return odbVar2.m(k97Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        jpa jpaVar;
        jpa jpaVar2;
        jpa jpaVar3;
        jpa jpaVar4;
        odb odbVar = this.s;
        if (odbVar != null && !this.h) {
            oqa oqaVar = this.G;
            boolean z = oqaVar.o1;
            jpa[] jpaVarArr = oqaVar.n0;
            int[] iArr = oqaVar.p1;
            if ((!z || (oqaVar.n1 && odbVar.g() > 1)) && this.s.g() > 0 && !oqaVar.w0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (jpaVarArr != null && (jpaVar3 = jpaVarArr[0]) != null && (jpaVar4 = jpaVarArr[1]) != null && jpaVar3.h != null && jpaVar4.h != null) {
                        oqaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    oqaVar.n1 = z2;
                } else if (oqaVar.n1) {
                    oqaVar.n1 = false;
                    iArr[1] = Math.max(2, fma.p1);
                    if (jpaVarArr != null && (jpaVar = jpaVarArr[0]) != null && (jpaVar2 = jpaVarArr[1]) != null && jpaVar.h != null && jpaVar2.h != null) {
                        oqaVar.E1(false);
                    }
                }
                oqaVar.o1 = true;
            }
        }
    }

    public final int O() {
        oqa oqaVar = this.G;
        voa voaVar = oqaVar.K;
        int[] iArr = oqaVar.p1;
        if (this == voaVar) {
            return iArr[0];
        }
        if (oqaVar.C1(this) != -1) {
            return iArr[1];
        }
        return oqaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((k97) this.s.i.get(i)).f1()));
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
            oqa oqaVar = this.G;
            if (oqaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = qh7.s1(this.s.c).O1().E(oqaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && ef9Var.f == 19) {
            View view = ef9Var.a;
            if (view instanceof sqa) {
                sqa sqaVar = (sqa) view;
                sqaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    udb udbVar = (udb) arrayList.get(i);
                    sqaVar.g0 = false;
                    k97 k97Var = udbVar.L;
                    if (k97Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = udbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = udbVar.f;
                        k97 k97Var2 = new k97(this.s.c, tL_storyItem);
                        udbVar.L = k97Var2;
                        k97Var2.m = udbVar;
                        k97Var = k97Var2;
                    }
                    sqaVar.k(O(), k97Var, false);
                    sqaVar.e0 = true;
                    sqaVar.setReorder(false);
                    sqaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    k97 k97Var3 = (k97) this.s.i.get(size);
                    if (k97Var3 != null && this.s.m(k97Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sqaVar.g0 = z;
                    oqa oqaVar = this.G;
                    if (!oqaVar.o0() && !sqaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    sqaVar.setReorder(z2);
                    sqaVar.h = oqaVar.u0();
                    sqaVar.k(O(), k97Var3, false);
                    if (oqaVar.F1 && k97Var3 != null) {
                        SparseArray[] sparseArrayArr = oqaVar.c1;
                        if (k97.B0(k97Var3.k) == oqaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(k97Var3.f1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        sqaVar.i(z3, true);
                    } else {
                        sqaVar.i(false, false);
                    }
                    sqaVar.l(this.y, false);
                    return;
                }
                sqaVar.g0 = false;
                sqaVar.k(O(), null, false);
                sqaVar.e0 = true;
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ef9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof sqa) {
            ((sqa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public lqa(oqa oqaVar, Context context, boolean z) {
        this(oqaVar, context, 0, z);
    }
}
