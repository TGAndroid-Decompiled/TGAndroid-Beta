package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class pla extends mla {
    public final ArrayList E;
    public boolean F;
    public final sla G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public l8b s;
    public final int w;
    public final nla x;
    public boolean y;

    public pla(defpackage.sla r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pla.<init>(sla, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        y57 y57Var;
        TL_stories.StoryItem storyItem;
        l8b l8bVar = this.s;
        if (l8bVar == null || i < 0 || i >= l8bVar.i.size() || (y57Var = (y57) this.s.i.get(i)) == null || (storyItem = y57Var.l) == null) {
            return null;
        }
        return sc6.e0(storyItem.date, true);
    }

    @Override
    public final void I() {
        int i;
        if (this.h) {
            i = 9;
        } else {
            i = 8;
        }
        this.G.n1(i, true);
    }

    public final boolean M(int i) {
        l8b l8bVar;
        if (!this.h && (l8bVar = this.s) != null) {
            if (l8bVar instanceof f8b) {
                sla slaVar = this.G;
                TLRPC.User X1 = ce7.s1(slaVar.y1.getCurrentAccount()).X1(Long.valueOf(slaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < l8bVar.i.size()) {
                y57 y57Var = (y57) this.s.i.get(i);
                l8b l8bVar2 = this.s;
                if (l8bVar2.f > 0) {
                    return true;
                }
                return l8bVar2.m(y57Var.e1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        nka nkaVar;
        nka nkaVar2;
        nka nkaVar3;
        nka nkaVar4;
        l8b l8bVar = this.s;
        if (l8bVar != null && !this.h) {
            sla slaVar = this.G;
            boolean z = slaVar.o1;
            nka[] nkaVarArr = slaVar.n0;
            int[] iArr = slaVar.p1;
            if ((!z || (slaVar.n1 && l8bVar.g() > 1)) && this.s.g() > 0 && !slaVar.s0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (nkaVarArr != null && (nkaVar3 = nkaVarArr[0]) != null && (nkaVar4 = nkaVarArr[1]) != null && nkaVar3.h != null && nkaVar4.h != null) {
                        slaVar.z1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    slaVar.n1 = z2;
                } else if (slaVar.n1) {
                    slaVar.n1 = false;
                    iArr[1] = Math.max(2, kha.q1);
                    if (nkaVarArr != null && (nkaVar = nkaVarArr[0]) != null && (nkaVar2 = nkaVarArr[1]) != null && nkaVar.h != null && nkaVar2.h != null) {
                        slaVar.z1(false);
                    }
                }
                slaVar.o1 = true;
            }
        }
    }

    public final int O() {
        sla slaVar = this.G;
        zja zjaVar = slaVar.K;
        int[] iArr = slaVar.p1;
        if (this == zjaVar) {
            return iArr[0];
        }
        if (slaVar.x1(this) != -1) {
            return iArr[1];
        }
        return slaVar.t1;
    }

    public final void P() {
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
        if (!this.s.l() || !this.G.d0()) {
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
            sla slaVar = this.G;
            if (slaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ce7.s1(this.s.c).O1().E(slaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && na9Var.f == 19) {
            View view = na9Var.a;
            if (view instanceof vla) {
                vla vlaVar = (vla) view;
                vlaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    r8b r8bVar = (r8b) arrayList.get(i);
                    vlaVar.g0 = false;
                    y57 y57Var = r8bVar.L;
                    if (y57Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = r8bVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = r8bVar.f;
                        y57 y57Var2 = new y57(this.s.c, tL_storyItem);
                        r8bVar.L = y57Var2;
                        y57Var2.m = r8bVar;
                        y57Var = y57Var2;
                    }
                    vlaVar.k(O(), y57Var, false);
                    vlaVar.e0 = true;
                    vlaVar.setReorder(false);
                    vlaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    y57 y57Var3 = (y57) this.s.i.get(size);
                    if (y57Var3 != null && this.s.m(y57Var3.e1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vlaVar.g0 = z;
                    sla slaVar = this.G;
                    if (!slaVar.l0() && !vlaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    vlaVar.setReorder(z2);
                    vlaVar.h = slaVar.q0();
                    vlaVar.k(O(), y57Var3, false);
                    if (slaVar.F1 && y57Var3 != null) {
                        SparseArray[] sparseArrayArr = slaVar.c1;
                        if (y57.B0(y57Var3.k) == slaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(y57Var3.e1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        vlaVar.i(z3, true);
                    } else {
                        vlaVar.i(false, false);
                    }
                    vlaVar.l(this.y, false);
                    return;
                }
                vlaVar.g0 = false;
                vlaVar.k(O(), null, false);
                vlaVar.e0 = true;
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        na9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof vla) {
            ((vla) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public pla(sla slaVar, Context context, boolean z) {
        this(slaVar, context, 0, z);
    }
}
