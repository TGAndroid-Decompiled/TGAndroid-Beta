package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class ksa extends hsa {
    public final ArrayList E;
    public boolean F;
    public final nsa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public rfb s;
    public final int w;
    public final isa x;
    public boolean y;

    public ksa(defpackage.nsa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ksa.<init>(nsa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        xa7 xa7Var;
        TL_stories.StoryItem storyItem;
        rfb rfbVar = this.s;
        if (rfbVar == null || i < 0 || i >= rfbVar.i.size() || (xa7Var = (xa7) this.s.i.get(i)) == null || (storyItem = xa7Var.l) == null) {
            return null;
        }
        return fi6.e0(storyItem.date, true);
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
        rfb rfbVar;
        if (!this.h && (rfbVar = this.s) != null) {
            if (rfbVar instanceof lfb) {
                nsa nsaVar = this.G;
                TLRPC.User X1 = ij7.s1(nsaVar.y1.getCurrentAccount()).X1(Long.valueOf(nsaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < rfbVar.i.size()) {
                xa7 xa7Var = (xa7) this.s.i.get(i);
                rfb rfbVar2 = this.s;
                if (rfbVar2.f > 0) {
                    return true;
                }
                return rfbVar2.m(xa7Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        gra graVar;
        gra graVar2;
        gra graVar3;
        gra graVar4;
        rfb rfbVar = this.s;
        if (rfbVar != null && !this.h) {
            nsa nsaVar = this.G;
            boolean z = nsaVar.o1;
            gra[] graVarArr = nsaVar.n0;
            int[] iArr = nsaVar.p1;
            if ((!z || (nsaVar.n1 && rfbVar.g() > 1)) && this.s.g() > 0 && !nsaVar.w0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (graVarArr != null && (graVar3 = graVarArr[0]) != null && (graVar4 = graVarArr[1]) != null && graVar3.h != null && graVar4.h != null) {
                        nsaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    nsaVar.n1 = z2;
                } else if (nsaVar.n1) {
                    nsaVar.n1 = false;
                    iArr[1] = Math.max(2, doa.q1);
                    if (graVarArr != null && (graVar = graVarArr[0]) != null && (graVar2 = graVarArr[1]) != null && graVar.h != null && graVar2.h != null) {
                        nsaVar.E1(false);
                    }
                }
                nsaVar.o1 = true;
            }
        }
    }

    public final int O() {
        nsa nsaVar = this.G;
        sqa sqaVar = nsaVar.K;
        int[] iArr = nsaVar.p1;
        if (this == sqaVar) {
            return iArr[0];
        }
        if (nsaVar.C1(this) != -1) {
            return iArr[1];
        }
        return nsaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((xa7) this.s.i.get(i)).f1()));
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
            nsa nsaVar = this.G;
            if (nsaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ij7.s1(this.s.c).O1().E(nsaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && bh9Var.f == 19) {
            View view = bh9Var.a;
            if (view instanceof qsa) {
                qsa qsaVar = (qsa) view;
                qsaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    xfb xfbVar = (xfb) arrayList.get(i);
                    qsaVar.g0 = false;
                    xa7 xa7Var = xfbVar.L;
                    if (xa7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = xfbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = xfbVar.f;
                        xa7 xa7Var2 = new xa7(this.s.c, tL_storyItem);
                        xfbVar.L = xa7Var2;
                        xa7Var2.m = xfbVar;
                        xa7Var = xa7Var2;
                    }
                    qsaVar.k(O(), xa7Var, false);
                    qsaVar.e0 = true;
                    qsaVar.setReorder(false);
                    qsaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    xa7 xa7Var3 = (xa7) this.s.i.get(size);
                    if (xa7Var3 != null && this.s.m(xa7Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qsaVar.g0 = z;
                    nsa nsaVar = this.G;
                    if (!nsaVar.o0() && !qsaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    qsaVar.setReorder(z2);
                    qsaVar.h = nsaVar.u0();
                    qsaVar.k(O(), xa7Var3, false);
                    if (nsaVar.F1 && xa7Var3 != null) {
                        SparseArray[] sparseArrayArr = nsaVar.c1;
                        if (xa7.B0(xa7Var3.k) == nsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(xa7Var3.f1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        qsaVar.i(z3, true);
                    } else {
                        qsaVar.i(false, false);
                    }
                    qsaVar.l(this.y, false);
                    return;
                }
                qsaVar.g0 = false;
                qsaVar.k(O(), null, false);
                qsaVar.e0 = true;
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        bh9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof qsa) {
            ((qsa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public ksa(nsa nsaVar, Context context, boolean z) {
        this(nsaVar, context, 0, z);
    }
}
