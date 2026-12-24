package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class hua extends eua {
    public final ArrayList E;
    public boolean F;
    public final kua G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public rhb s;
    public final int w;
    public final fua x;
    public boolean y;

    public hua(defpackage.kua r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hua.<init>(kua, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        fc7 fc7Var;
        TL_stories.StoryItem storyItem;
        rhb rhbVar = this.s;
        if (rhbVar == null || i < 0 || i >= rhbVar.i.size() || (fc7Var = (fc7) this.s.i.get(i)) == null || (storyItem = fc7Var.l) == null) {
            return null;
        }
        return wi6.e0(storyItem.date, true);
    }

    @Override
    public final void I() {
        int i;
        if (this.h) {
            i = 9;
        } else {
            i = 8;
        }
        this.G.t1(i, true);
    }

    public final boolean M(int i) {
        rhb rhbVar;
        if (!this.h && (rhbVar = this.s) != null) {
            if (rhbVar instanceof lhb) {
                kua kuaVar = this.G;
                TLRPC.User Z1 = pk7.u1(kuaVar.h1.getCurrentAccount()).Z1(Long.valueOf(kuaVar.Z0));
                if (Z1 != null && Z1.bot && Z1.bot_has_main_app && Z1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < rhbVar.i.size()) {
                fc7 fc7Var = (fc7) this.s.i.get(i);
                rhb rhbVar2 = this.s;
                if (rhbVar2.f > 0) {
                    return true;
                }
                return rhbVar2.m(fc7Var.i1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        gta gtaVar;
        gta gtaVar2;
        gta gtaVar3;
        gta gtaVar4;
        rhb rhbVar = this.s;
        if (rhbVar != null && !this.h) {
            kua kuaVar = this.G;
            boolean z = kuaVar.b1;
            gta[] gtaVarArr = kuaVar.V;
            int[] iArr = kuaVar.c1;
            if ((!z || (kuaVar.a1 && rhbVar.g() > 1)) && this.s.g() > 0 && !kuaVar.y0()) {
                kuaVar.w();
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (gtaVarArr != null && (gtaVar3 = gtaVarArr[0]) != null && (gtaVar4 = gtaVarArr[1]) != null && gtaVar3.h != null && gtaVar4.h != null) {
                        kuaVar.D1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    kuaVar.a1 = z2;
                } else if (kuaVar.a1) {
                    kuaVar.a1 = false;
                    iArr[1] = Math.max(2, hqa.r1);
                    if (gtaVarArr != null && (gtaVar = gtaVarArr[0]) != null && (gtaVar2 = gtaVarArr[1]) != null && gtaVar.h != null && gtaVar2.h != null) {
                        kuaVar.D1(false);
                    }
                }
                kuaVar.b1 = true;
            }
        }
    }

    public final int O() {
        kua kuaVar = this.G;
        if (this == kuaVar.n) {
            return kuaVar.c1[0];
        }
        return kuaVar.c1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((fc7) this.s.i.get(i)).i1()));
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
            kua kuaVar = this.G;
            if (kuaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = pk7.u1(this.s.c).Q1().E(kuaVar.Z0);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && cj9Var.f == 19) {
            View view = cj9Var.a;
            if (view instanceof nua) {
                nua nuaVar = (nua) view;
                nuaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    xhb xhbVar = (xhb) arrayList.get(i);
                    nuaVar.g0 = false;
                    fc7 fc7Var = xhbVar.L;
                    if (fc7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = xhbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = xhbVar.f;
                        fc7 fc7Var2 = new fc7(this.s.c, tL_storyItem);
                        xhbVar.L = fc7Var2;
                        fc7Var2.m = xhbVar;
                        fc7Var = fc7Var2;
                    }
                    nuaVar.k(O(), fc7Var, false);
                    nuaVar.e0 = true;
                    nuaVar.setReorder(false);
                    nuaVar.j(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    fc7 fc7Var3 = (fc7) this.s.i.get(size);
                    if (fc7Var3 != null && this.s.m(fc7Var3.i1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nuaVar.g0 = z;
                    kua kuaVar = this.G;
                    if (!kuaVar.o0() && !nuaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    nuaVar.setReorder(z2);
                    nuaVar.h = kuaVar.w0();
                    nuaVar.k(O(), fc7Var3, false);
                    if (kuaVar.o1 && fc7Var3 != null) {
                        SparseArray[] sparseArrayArr = kuaVar.P0;
                        if (fc7.E0(fc7Var3.k) == kuaVar.Z0) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(fc7Var3.i1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        nuaVar.j(z3, true);
                    } else {
                        nuaVar.j(false, false);
                    }
                    nuaVar.l(this.y, false);
                    return;
                }
                nuaVar.g0 = false;
                nuaVar.k(O(), null, false);
                nuaVar.e0 = true;
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        cj9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof nua) {
            ((nua) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }
}
