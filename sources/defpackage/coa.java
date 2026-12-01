package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class coa extends zna {
    public final ArrayList E;
    public boolean F;
    public final foa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public xab s;
    public final int w;
    public final aoa x;
    public boolean y;

    public coa(defpackage.foa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coa.<init>(foa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        z77 z77Var;
        TL_stories.StoryItem storyItem;
        xab xabVar = this.s;
        if (xabVar == null || i < 0 || i >= xabVar.i.size() || (z77Var = (z77) this.s.i.get(i)) == null || (storyItem = z77Var.l) == null) {
            return null;
        }
        return ue6.e0(storyItem.date, true);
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
        xab xabVar;
        if (!this.h && (xabVar = this.s) != null) {
            if (xabVar instanceof rab) {
                foa foaVar = this.G;
                TLRPC.User X1 = fg7.s1(foaVar.y1.getCurrentAccount()).X1(Long.valueOf(foaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < xabVar.i.size()) {
                z77 z77Var = (z77) this.s.i.get(i);
                xab xabVar2 = this.s;
                if (xabVar2.f > 0) {
                    return true;
                }
                return xabVar2.m(z77Var.e1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        zma zmaVar;
        zma zmaVar2;
        zma zmaVar3;
        zma zmaVar4;
        xab xabVar = this.s;
        if (xabVar != null && !this.h) {
            foa foaVar = this.G;
            boolean z = foaVar.o1;
            zma[] zmaVarArr = foaVar.n0;
            int[] iArr = foaVar.p1;
            if ((!z || (foaVar.n1 && xabVar.g() > 1)) && this.s.g() > 0 && !foaVar.s0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (zmaVarArr != null && (zmaVar3 = zmaVarArr[0]) != null && (zmaVar4 = zmaVarArr[1]) != null && zmaVar3.h != null && zmaVar4.h != null) {
                        foaVar.z1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    foaVar.n1 = z2;
                } else if (foaVar.n1) {
                    foaVar.n1 = false;
                    iArr[1] = Math.max(2, wja.q1);
                    if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null && (zmaVar2 = zmaVarArr[1]) != null && zmaVar.h != null && zmaVar2.h != null) {
                        foaVar.z1(false);
                    }
                }
                foaVar.o1 = true;
            }
        }
    }

    public final int O() {
        foa foaVar = this.G;
        lma lmaVar = foaVar.K;
        int[] iArr = foaVar.p1;
        if (this == lmaVar) {
            return iArr[0];
        }
        if (foaVar.x1(this) != -1) {
            return iArr[1];
        }
        return foaVar.t1;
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
            foa foaVar = this.G;
            if (foaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = fg7.s1(this.s.c).O1().E(foaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && zc9Var.f == 19) {
            View view = zc9Var.a;
            if (view instanceof joa) {
                joa joaVar = (joa) view;
                joaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    dbb dbbVar = (dbb) arrayList.get(i);
                    joaVar.g0 = false;
                    z77 z77Var = dbbVar.L;
                    if (z77Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = dbbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = dbbVar.f;
                        z77 z77Var2 = new z77(this.s.c, tL_storyItem);
                        dbbVar.L = z77Var2;
                        z77Var2.m = dbbVar;
                        z77Var = z77Var2;
                    }
                    joaVar.k(O(), z77Var, false);
                    joaVar.e0 = true;
                    joaVar.setReorder(false);
                    joaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    z77 z77Var3 = (z77) this.s.i.get(size);
                    if (z77Var3 != null && this.s.m(z77Var3.e1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    joaVar.g0 = z;
                    foa foaVar = this.G;
                    if (!foaVar.l0() && !joaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    joaVar.setReorder(z2);
                    joaVar.h = foaVar.q0();
                    joaVar.k(O(), z77Var3, false);
                    if (foaVar.F1 && z77Var3 != null) {
                        SparseArray[] sparseArrayArr = foaVar.c1;
                        if (z77.B0(z77Var3.k) == foaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(z77Var3.e1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        joaVar.i(z3, true);
                    } else {
                        joaVar.i(false, false);
                    }
                    joaVar.l(this.y, false);
                    return;
                }
                joaVar.g0 = false;
                joaVar.k(O(), null, false);
                joaVar.e0 = true;
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        zc9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof joa) {
            ((joa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public coa(foa foaVar, Context context, boolean z) {
        this(foaVar, context, 0, z);
    }
}
