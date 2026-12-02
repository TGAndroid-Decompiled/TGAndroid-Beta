package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class roa extends ooa {
    public final ArrayList E;
    public boolean F;
    public final uoa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public qbb s;
    public final int w;
    public final poa x;
    public boolean y;

    public roa(defpackage.uoa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roa.<init>(uoa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        t87 t87Var;
        TL_stories.StoryItem storyItem;
        qbb qbbVar = this.s;
        if (qbbVar == null || i < 0 || i >= qbbVar.i.size() || (t87Var = (t87) this.s.i.get(i)) == null || (storyItem = t87Var.l) == null) {
            return null;
        }
        return pf6.e0(storyItem.date, true);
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
        qbb qbbVar;
        if (!this.h && (qbbVar = this.s) != null) {
            if (qbbVar instanceof kbb) {
                uoa uoaVar = this.G;
                TLRPC.User X1 = zg7.s1(uoaVar.y1.getCurrentAccount()).X1(Long.valueOf(uoaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < qbbVar.i.size()) {
                t87 t87Var = (t87) this.s.i.get(i);
                qbb qbbVar2 = this.s;
                if (qbbVar2.f > 0) {
                    return true;
                }
                return qbbVar2.m(t87Var.e1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        ona onaVar;
        ona onaVar2;
        ona onaVar3;
        ona onaVar4;
        qbb qbbVar = this.s;
        if (qbbVar != null && !this.h) {
            uoa uoaVar = this.G;
            boolean z = uoaVar.o1;
            ona[] onaVarArr = uoaVar.n0;
            int[] iArr = uoaVar.p1;
            if ((!z || (uoaVar.n1 && qbbVar.g() > 1)) && this.s.g() > 0 && !uoaVar.s0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (onaVarArr != null && (onaVar3 = onaVarArr[0]) != null && (onaVar4 = onaVarArr[1]) != null && onaVar3.h != null && onaVar4.h != null) {
                        uoaVar.z1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    uoaVar.n1 = z2;
                } else if (uoaVar.n1) {
                    uoaVar.n1 = false;
                    iArr[1] = Math.max(2, mka.p1);
                    if (onaVarArr != null && (onaVar = onaVarArr[0]) != null && (onaVar2 = onaVarArr[1]) != null && onaVar.h != null && onaVar2.h != null) {
                        uoaVar.z1(false);
                    }
                }
                uoaVar.o1 = true;
            }
        }
    }

    public final int O() {
        uoa uoaVar = this.G;
        ana anaVar = uoaVar.K;
        int[] iArr = uoaVar.p1;
        if (this == anaVar) {
            return iArr[0];
        }
        if (uoaVar.x1(this) != -1) {
            return iArr[1];
        }
        return uoaVar.t1;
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
            uoa uoaVar = this.G;
            if (uoaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = zg7.s1(this.s.c).O1().E(uoaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && pd9Var.f == 19) {
            View view = pd9Var.a;
            if (view instanceof yoa) {
                yoa yoaVar = (yoa) view;
                yoaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    wbb wbbVar = (wbb) arrayList.get(i);
                    yoaVar.g0 = false;
                    t87 t87Var = wbbVar.L;
                    if (t87Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = wbbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = wbbVar.f;
                        t87 t87Var2 = new t87(this.s.c, tL_storyItem);
                        wbbVar.L = t87Var2;
                        t87Var2.m = wbbVar;
                        t87Var = t87Var2;
                    }
                    yoaVar.k(O(), t87Var, false);
                    yoaVar.e0 = true;
                    yoaVar.setReorder(false);
                    yoaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    t87 t87Var3 = (t87) this.s.i.get(size);
                    if (t87Var3 != null && this.s.m(t87Var3.e1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yoaVar.g0 = z;
                    uoa uoaVar = this.G;
                    if (!uoaVar.l0() && !yoaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    yoaVar.setReorder(z2);
                    yoaVar.h = uoaVar.q0();
                    yoaVar.k(O(), t87Var3, false);
                    if (uoaVar.F1 && t87Var3 != null) {
                        SparseArray[] sparseArrayArr = uoaVar.c1;
                        if (t87.B0(t87Var3.k) == uoaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(t87Var3.e1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yoaVar.i(z3, true);
                    } else {
                        yoaVar.i(false, false);
                    }
                    yoaVar.l(this.y, false);
                    return;
                }
                yoaVar.g0 = false;
                yoaVar.k(O(), null, false);
                yoaVar.e0 = true;
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        pd9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof yoa) {
            ((yoa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public roa(uoa uoaVar, Context context, boolean z) {
        this(uoaVar, context, 0, z);
    }
}
