package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class boa extends yna {
    public final ArrayList E;
    public boolean F;
    public final eoa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public wab s;
    public final int w;
    public final zna x;
    public boolean y;

    public boa(defpackage.eoa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.boa.<init>(eoa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        a87 a87Var;
        TL_stories.StoryItem storyItem;
        wab wabVar = this.s;
        if (wabVar == null || i < 0 || i >= wabVar.i.size() || (a87Var = (a87) this.s.i.get(i)) == null || (storyItem = a87Var.l) == null) {
            return null;
        }
        return ve6.e0(storyItem.date, true);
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
        wab wabVar;
        if (!this.h && (wabVar = this.s) != null) {
            if (wabVar instanceof qab) {
                eoa eoaVar = this.G;
                TLRPC.User X1 = fg7.s1(eoaVar.y1.getCurrentAccount()).X1(Long.valueOf(eoaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < wabVar.i.size()) {
                a87 a87Var = (a87) this.s.i.get(i);
                wab wabVar2 = this.s;
                if (wabVar2.f > 0) {
                    return true;
                }
                return wabVar2.m(a87Var.e1());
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
        wab wabVar = this.s;
        if (wabVar != null && !this.h) {
            eoa eoaVar = this.G;
            boolean z = eoaVar.o1;
            zma[] zmaVarArr = eoaVar.n0;
            int[] iArr = eoaVar.p1;
            if ((!z || (eoaVar.n1 && wabVar.g() > 1)) && this.s.g() > 0 && !eoaVar.s0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (zmaVarArr != null && (zmaVar3 = zmaVarArr[0]) != null && (zmaVar4 = zmaVarArr[1]) != null && zmaVar3.h != null && zmaVar4.h != null) {
                        eoaVar.z1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    eoaVar.n1 = z2;
                } else if (eoaVar.n1) {
                    eoaVar.n1 = false;
                    iArr[1] = Math.max(2, vja.q1);
                    if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null && (zmaVar2 = zmaVarArr[1]) != null && zmaVar.h != null && zmaVar2.h != null) {
                        eoaVar.z1(false);
                    }
                }
                eoaVar.o1 = true;
            }
        }
    }

    public final int O() {
        eoa eoaVar = this.G;
        lma lmaVar = eoaVar.K;
        int[] iArr = eoaVar.p1;
        if (this == lmaVar) {
            return iArr[0];
        }
        if (eoaVar.x1(this) != -1) {
            return iArr[1];
        }
        return eoaVar.t1;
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
            eoa eoaVar = this.G;
            if (eoaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = fg7.s1(this.s.c).O1().E(eoaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && yc9Var.f == 19) {
            View view = yc9Var.a;
            if (view instanceof ioa) {
                ioa ioaVar = (ioa) view;
                ioaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    cbb cbbVar = (cbb) arrayList.get(i);
                    ioaVar.g0 = false;
                    a87 a87Var = cbbVar.L;
                    if (a87Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = cbbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = cbbVar.f;
                        a87 a87Var2 = new a87(this.s.c, tL_storyItem);
                        cbbVar.L = a87Var2;
                        a87Var2.m = cbbVar;
                        a87Var = a87Var2;
                    }
                    ioaVar.k(O(), a87Var, false);
                    ioaVar.e0 = true;
                    ioaVar.setReorder(false);
                    ioaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    a87 a87Var3 = (a87) this.s.i.get(size);
                    if (a87Var3 != null && this.s.m(a87Var3.e1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ioaVar.g0 = z;
                    eoa eoaVar = this.G;
                    if (!eoaVar.l0() && !ioaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ioaVar.setReorder(z2);
                    ioaVar.h = eoaVar.q0();
                    ioaVar.k(O(), a87Var3, false);
                    if (eoaVar.F1 && a87Var3 != null) {
                        SparseArray[] sparseArrayArr = eoaVar.c1;
                        if (a87.B0(a87Var3.k) == eoaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(a87Var3.e1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ioaVar.i(z3, true);
                    } else {
                        ioaVar.i(false, false);
                    }
                    ioaVar.l(this.y, false);
                    return;
                }
                ioaVar.g0 = false;
                ioaVar.k(O(), null, false);
                ioaVar.e0 = true;
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        yc9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof ioa) {
            ((ioa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public boa(eoa eoaVar, Context context, boolean z) {
        this(eoaVar, context, 0, z);
    }
}
