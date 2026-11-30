package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class vma extends sma {
    public final ArrayList E;
    public boolean F;
    public final yma G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public s9b s;
    public final int w;
    public final tma x;
    public boolean y;

    public vma(defpackage.yma r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vma.<init>(yma, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        a77 a77Var;
        TL_stories.StoryItem storyItem;
        s9b s9bVar = this.s;
        if (s9bVar == null || i < 0 || i >= s9bVar.i.size() || (a77Var = (a77) this.s.i.get(i)) == null || (storyItem = a77Var.l) == null) {
            return null;
        }
        return xd6.e0(storyItem.date, true);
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
        s9b s9bVar;
        if (!this.h && (s9bVar = this.s) != null) {
            if (s9bVar instanceof m9b) {
                yma ymaVar = this.G;
                TLRPC.User X1 = ef7.s1(ymaVar.y1.getCurrentAccount()).X1(Long.valueOf(ymaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < s9bVar.i.size()) {
                a77 a77Var = (a77) this.s.i.get(i);
                s9b s9bVar2 = this.s;
                if (s9bVar2.f > 0) {
                    return true;
                }
                return s9bVar2.m(a77Var.e1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        tla tlaVar;
        tla tlaVar2;
        tla tlaVar3;
        tla tlaVar4;
        s9b s9bVar = this.s;
        if (s9bVar != null && !this.h) {
            yma ymaVar = this.G;
            boolean z = ymaVar.o1;
            tla[] tlaVarArr = ymaVar.n0;
            int[] iArr = ymaVar.p1;
            if ((!z || (ymaVar.n1 && s9bVar.g() > 1)) && this.s.g() > 0 && !ymaVar.s0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (tlaVarArr != null && (tlaVar3 = tlaVarArr[0]) != null && (tlaVar4 = tlaVarArr[1]) != null && tlaVar3.h != null && tlaVar4.h != null) {
                        ymaVar.z1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    ymaVar.n1 = z2;
                } else if (ymaVar.n1) {
                    ymaVar.n1 = false;
                    iArr[1] = Math.max(2, qia.q1);
                    if (tlaVarArr != null && (tlaVar = tlaVarArr[0]) != null && (tlaVar2 = tlaVarArr[1]) != null && tlaVar.h != null && tlaVar2.h != null) {
                        ymaVar.z1(false);
                    }
                }
                ymaVar.o1 = true;
            }
        }
    }

    public final int O() {
        yma ymaVar = this.G;
        fla flaVar = ymaVar.K;
        int[] iArr = ymaVar.p1;
        if (this == flaVar) {
            return iArr[0];
        }
        if (ymaVar.x1(this) != -1) {
            return iArr[1];
        }
        return ymaVar.t1;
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
            yma ymaVar = this.G;
            if (ymaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ef7.s1(this.s.c).O1().E(ymaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && ub9Var.f == 19) {
            View view = ub9Var.a;
            if (view instanceof cna) {
                cna cnaVar = (cna) view;
                cnaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    y9b y9bVar = (y9b) arrayList.get(i);
                    cnaVar.g0 = false;
                    a77 a77Var = y9bVar.L;
                    if (a77Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = y9bVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = y9bVar.f;
                        a77 a77Var2 = new a77(this.s.c, tL_storyItem);
                        y9bVar.L = a77Var2;
                        a77Var2.m = y9bVar;
                        a77Var = a77Var2;
                    }
                    cnaVar.k(O(), a77Var, false);
                    cnaVar.e0 = true;
                    cnaVar.setReorder(false);
                    cnaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    a77 a77Var3 = (a77) this.s.i.get(size);
                    if (a77Var3 != null && this.s.m(a77Var3.e1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cnaVar.g0 = z;
                    yma ymaVar = this.G;
                    if (!ymaVar.l0() && !cnaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    cnaVar.setReorder(z2);
                    cnaVar.h = ymaVar.q0();
                    cnaVar.k(O(), a77Var3, false);
                    if (ymaVar.F1 && a77Var3 != null) {
                        SparseArray[] sparseArrayArr = ymaVar.c1;
                        if (a77.B0(a77Var3.k) == ymaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(a77Var3.e1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        cnaVar.i(z3, true);
                    } else {
                        cnaVar.i(false, false);
                    }
                    cnaVar.l(this.y, false);
                    return;
                }
                cnaVar.g0 = false;
                cnaVar.k(O(), null, false);
                cnaVar.e0 = true;
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ub9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof cna) {
            ((cna) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public vma(yma ymaVar, Context context, boolean z) {
        this(ymaVar, context, 0, z);
    }
}
