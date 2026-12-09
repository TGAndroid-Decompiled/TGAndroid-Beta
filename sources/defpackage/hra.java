package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class hra extends era {
    public final ArrayList E;
    public boolean F;
    public final kra G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public keb s;
    public final int w;
    public final fra x;
    public boolean y;

    public hra(defpackage.kra r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hra.<init>(kra, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        pa7 pa7Var;
        TL_stories.StoryItem storyItem;
        keb kebVar = this.s;
        if (kebVar == null || i < 0 || i >= kebVar.i.size() || (pa7Var = (pa7) this.s.i.get(i)) == null || (storyItem = pa7Var.l) == null) {
            return null;
        }
        return kh6.e0(storyItem.date, true);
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

    public final boolean L(int i) {
        keb kebVar;
        if (!this.h && (kebVar = this.s) != null) {
            if (kebVar instanceof eeb) {
                kra kraVar = this.G;
                TLRPC.User X1 = xi7.s1(kraVar.y1.getCurrentAccount()).X1(Long.valueOf(kraVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < kebVar.i.size()) {
                pa7 pa7Var = (pa7) this.s.i.get(i);
                keb kebVar2 = this.s;
                if (kebVar2.f > 0) {
                    return true;
                }
                return kebVar2.m(pa7Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void M() {
        eqa eqaVar;
        eqa eqaVar2;
        eqa eqaVar3;
        eqa eqaVar4;
        keb kebVar = this.s;
        if (kebVar != null && !this.h) {
            kra kraVar = this.G;
            boolean z = kraVar.o1;
            eqa[] eqaVarArr = kraVar.n0;
            int[] iArr = kraVar.p1;
            if ((!z || (kraVar.n1 && kebVar.g() > 1)) && this.s.g() > 0 && !kraVar.w0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (eqaVarArr != null && (eqaVar3 = eqaVarArr[0]) != null && (eqaVar4 = eqaVarArr[1]) != null && eqaVar3.h != null && eqaVar4.h != null) {
                        kraVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    kraVar.n1 = z2;
                } else if (kraVar.n1) {
                    kraVar.n1 = false;
                    iArr[1] = Math.max(2, bna.p1);
                    if (eqaVarArr != null && (eqaVar = eqaVarArr[0]) != null && (eqaVar2 = eqaVarArr[1]) != null && eqaVar.h != null && eqaVar2.h != null) {
                        kraVar.E1(false);
                    }
                }
                kraVar.o1 = true;
            }
        }
    }

    public final int N() {
        kra kraVar = this.G;
        qpa qpaVar = kraVar.K;
        int[] iArr = kraVar.p1;
        if (this == qpaVar) {
            return iArr[0];
        }
        if (kraVar.C1(this) != -1) {
            return iArr[1];
        }
        return kraVar.t1;
    }

    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((pa7) this.s.i.get(i)).f1()));
            }
        }
        return arrayList;
    }

    public final void P() {
        if (this.s == null) {
            return;
        }
        int N = N();
        this.s.p(Math.min(100, Math.max(1, N / 2) * N * N), false);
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
            kra kraVar = this.G;
            if (kraVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = xi7.s1(this.s.c).O1().E(kraVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        M();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && ig9Var.f == 19) {
            View view = ig9Var.a;
            if (view instanceof ora) {
                ora oraVar = (ora) view;
                oraVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    qeb qebVar = (qeb) arrayList.get(i);
                    oraVar.g0 = false;
                    pa7 pa7Var = qebVar.L;
                    if (pa7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = qebVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = qebVar.f;
                        pa7 pa7Var2 = new pa7(this.s.c, tL_storyItem);
                        qebVar.L = pa7Var2;
                        pa7Var2.m = qebVar;
                        pa7Var = pa7Var2;
                    }
                    oraVar.k(N(), pa7Var, false);
                    oraVar.e0 = true;
                    oraVar.setReorder(false);
                    oraVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    pa7 pa7Var3 = (pa7) this.s.i.get(size);
                    if (pa7Var3 != null && this.s.m(pa7Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    oraVar.g0 = z;
                    kra kraVar = this.G;
                    if (!kraVar.o0() && !oraVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    oraVar.setReorder(z2);
                    oraVar.h = kraVar.u0();
                    oraVar.k(N(), pa7Var3, false);
                    if (kraVar.F1 && pa7Var3 != null) {
                        SparseArray[] sparseArrayArr = kraVar.c1;
                        if (pa7.B0(pa7Var3.k) == kraVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(pa7Var3.f1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        oraVar.i(z3, true);
                    } else {
                        oraVar.i(false, false);
                    }
                    oraVar.l(this.y, false);
                    return;
                }
                oraVar.g0 = false;
                oraVar.k(N(), null, false);
                oraVar.e0 = true;
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        ig9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof ora) {
            ((ora) view).e0 = true;
        }
        return x;
    }

    public hra(kra kraVar, Context context, boolean z) {
        this(kraVar, context, 0, z);
    }
}
