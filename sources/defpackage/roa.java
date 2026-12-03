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
        u87 u87Var;
        TL_stories.StoryItem storyItem;
        qbb qbbVar = this.s;
        if (qbbVar == null || i < 0 || i >= qbbVar.i.size() || (u87Var = (u87) this.s.i.get(i)) == null || (storyItem = u87Var.l) == null) {
            return null;
        }
        return qf6.e0(storyItem.date, true);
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
        qbb qbbVar;
        if (!this.h && (qbbVar = this.s) != null) {
            if (qbbVar instanceof kbb) {
                uoa uoaVar = this.G;
                TLRPC.User X1 = ah7.s1(uoaVar.y1.getCurrentAccount()).X1(Long.valueOf(uoaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < qbbVar.i.size()) {
                u87 u87Var = (u87) this.s.i.get(i);
                qbb qbbVar2 = this.s;
                if (qbbVar2.f > 0) {
                    return true;
                }
                return qbbVar2.m(u87Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        pna pnaVar;
        pna pnaVar2;
        pna pnaVar3;
        pna pnaVar4;
        qbb qbbVar = this.s;
        if (qbbVar != null && !this.h) {
            uoa uoaVar = this.G;
            boolean z = uoaVar.o1;
            pna[] pnaVarArr = uoaVar.n0;
            int[] iArr = uoaVar.p1;
            if ((!z || (uoaVar.n1 && qbbVar.g() > 1)) && this.s.g() > 0 && !uoaVar.w0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (pnaVarArr != null && (pnaVar3 = pnaVarArr[0]) != null && (pnaVar4 = pnaVarArr[1]) != null && pnaVar3.h != null && pnaVar4.h != null) {
                        uoaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    uoaVar.n1 = z2;
                } else if (uoaVar.n1) {
                    uoaVar.n1 = false;
                    iArr[1] = Math.max(2, mka.p1);
                    if (pnaVarArr != null && (pnaVar = pnaVarArr[0]) != null && (pnaVar2 = pnaVarArr[1]) != null && pnaVar.h != null && pnaVar2.h != null) {
                        uoaVar.E1(false);
                    }
                }
                uoaVar.o1 = true;
            }
        }
    }

    public final int O() {
        uoa uoaVar = this.G;
        bna bnaVar = uoaVar.K;
        int[] iArr = uoaVar.p1;
        if (this == bnaVar) {
            return iArr[0];
        }
        if (uoaVar.C1(this) != -1) {
            return iArr[1];
        }
        return uoaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((u87) this.s.i.get(i)).f1()));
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
            uoa uoaVar = this.G;
            if (uoaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ah7.s1(this.s.c).O1().E(uoaVar.m1);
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
                    u87 u87Var = wbbVar.L;
                    if (u87Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = wbbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = wbbVar.f;
                        u87 u87Var2 = new u87(this.s.c, tL_storyItem);
                        wbbVar.L = u87Var2;
                        u87Var2.m = wbbVar;
                        u87Var = u87Var2;
                    }
                    yoaVar.k(O(), u87Var, false);
                    yoaVar.e0 = true;
                    yoaVar.setReorder(false);
                    yoaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    u87 u87Var3 = (u87) this.s.i.get(size);
                    if (u87Var3 != null && this.s.m(u87Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yoaVar.g0 = z;
                    uoa uoaVar = this.G;
                    if (!uoaVar.o0() && !yoaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    yoaVar.setReorder(z2);
                    yoaVar.h = uoaVar.u0();
                    yoaVar.k(O(), u87Var3, false);
                    if (uoaVar.F1 && u87Var3 != null) {
                        SparseArray[] sparseArrayArr = uoaVar.c1;
                        if (u87.B0(u87Var3.k) == uoaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(u87Var3.f1()) >= 0) {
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
