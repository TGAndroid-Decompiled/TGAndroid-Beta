package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class qoa extends noa {
    public final ArrayList E;
    public boolean F;
    public final toa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public pbb s;
    public final int w;
    public final ooa x;
    public boolean y;

    public qoa(defpackage.toa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qoa.<init>(toa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        s87 s87Var;
        TL_stories.StoryItem storyItem;
        pbb pbbVar = this.s;
        if (pbbVar == null || i < 0 || i >= pbbVar.i.size() || (s87Var = (s87) this.s.i.get(i)) == null || (storyItem = s87Var.l) == null) {
            return null;
        }
        return of6.e0(storyItem.date, true);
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
        pbb pbbVar;
        if (!this.h && (pbbVar = this.s) != null) {
            if (pbbVar instanceof jbb) {
                toa toaVar = this.G;
                TLRPC.User X1 = yg7.s1(toaVar.y1.getCurrentAccount()).X1(Long.valueOf(toaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < pbbVar.i.size()) {
                s87 s87Var = (s87) this.s.i.get(i);
                pbb pbbVar2 = this.s;
                if (pbbVar2.f > 0) {
                    return true;
                }
                return pbbVar2.m(s87Var.e1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        nna nnaVar;
        nna nnaVar2;
        nna nnaVar3;
        nna nnaVar4;
        pbb pbbVar = this.s;
        if (pbbVar != null && !this.h) {
            toa toaVar = this.G;
            boolean z = toaVar.o1;
            nna[] nnaVarArr = toaVar.n0;
            int[] iArr = toaVar.p1;
            if ((!z || (toaVar.n1 && pbbVar.g() > 1)) && this.s.g() > 0 && !toaVar.s0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (nnaVarArr != null && (nnaVar3 = nnaVarArr[0]) != null && (nnaVar4 = nnaVarArr[1]) != null && nnaVar3.h != null && nnaVar4.h != null) {
                        toaVar.z1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    toaVar.n1 = z2;
                } else if (toaVar.n1) {
                    toaVar.n1 = false;
                    iArr[1] = Math.max(2, lka.p1);
                    if (nnaVarArr != null && (nnaVar = nnaVarArr[0]) != null && (nnaVar2 = nnaVarArr[1]) != null && nnaVar.h != null && nnaVar2.h != null) {
                        toaVar.z1(false);
                    }
                }
                toaVar.o1 = true;
            }
        }
    }

    public final int O() {
        toa toaVar = this.G;
        zma zmaVar = toaVar.K;
        int[] iArr = toaVar.p1;
        if (this == zmaVar) {
            return iArr[0];
        }
        if (toaVar.x1(this) != -1) {
            return iArr[1];
        }
        return toaVar.t1;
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
            toa toaVar = this.G;
            if (toaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = yg7.s1(this.s.c).O1().E(toaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && od9Var.f == 19) {
            View view = od9Var.a;
            if (view instanceof xoa) {
                xoa xoaVar = (xoa) view;
                xoaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    vbb vbbVar = (vbb) arrayList.get(i);
                    xoaVar.g0 = false;
                    s87 s87Var = vbbVar.L;
                    if (s87Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = vbbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = vbbVar.f;
                        s87 s87Var2 = new s87(this.s.c, tL_storyItem);
                        vbbVar.L = s87Var2;
                        s87Var2.m = vbbVar;
                        s87Var = s87Var2;
                    }
                    xoaVar.k(O(), s87Var, false);
                    xoaVar.e0 = true;
                    xoaVar.setReorder(false);
                    xoaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    s87 s87Var3 = (s87) this.s.i.get(size);
                    if (s87Var3 != null && this.s.m(s87Var3.e1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xoaVar.g0 = z;
                    toa toaVar = this.G;
                    if (!toaVar.l0() && !xoaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    xoaVar.setReorder(z2);
                    xoaVar.h = toaVar.q0();
                    xoaVar.k(O(), s87Var3, false);
                    if (toaVar.F1 && s87Var3 != null) {
                        SparseArray[] sparseArrayArr = toaVar.c1;
                        if (s87.B0(s87Var3.k) == toaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(s87Var3.e1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        xoaVar.i(z3, true);
                    } else {
                        xoaVar.i(false, false);
                    }
                    xoaVar.l(this.y, false);
                    return;
                }
                xoaVar.g0 = false;
                xoaVar.k(O(), null, false);
                xoaVar.e0 = true;
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        od9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof xoa) {
            ((xoa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public qoa(toa toaVar, Context context, boolean z) {
        this(toaVar, context, 0, z);
    }
}
