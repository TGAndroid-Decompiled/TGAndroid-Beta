package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class osa extends lsa {
    public final ArrayList E;
    public boolean F;
    public final rsa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public vfb s;
    public final int w;
    public final msa x;
    public boolean y;

    public osa(defpackage.rsa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.osa.<init>(rsa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        bb7 bb7Var;
        TL_stories.StoryItem storyItem;
        vfb vfbVar = this.s;
        if (vfbVar == null || i < 0 || i >= vfbVar.i.size() || (bb7Var = (bb7) this.s.i.get(i)) == null || (storyItem = bb7Var.l) == null) {
            return null;
        }
        return ii6.e0(storyItem.date, true);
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
        vfb vfbVar;
        if (!this.h && (vfbVar = this.s) != null) {
            if (vfbVar instanceof pfb) {
                rsa rsaVar = this.G;
                TLRPC.User X1 = mj7.s1(rsaVar.y1.getCurrentAccount()).X1(Long.valueOf(rsaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < vfbVar.i.size()) {
                bb7 bb7Var = (bb7) this.s.i.get(i);
                vfb vfbVar2 = this.s;
                if (vfbVar2.f > 0) {
                    return true;
                }
                return vfbVar2.m(bb7Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        lra lraVar;
        lra lraVar2;
        lra lraVar3;
        lra lraVar4;
        vfb vfbVar = this.s;
        if (vfbVar != null && !this.h) {
            rsa rsaVar = this.G;
            boolean z = rsaVar.o1;
            lra[] lraVarArr = rsaVar.n0;
            int[] iArr = rsaVar.p1;
            if ((!z || (rsaVar.n1 && vfbVar.g() > 1)) && this.s.g() > 0 && !rsaVar.w0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (lraVarArr != null && (lraVar3 = lraVarArr[0]) != null && (lraVar4 = lraVarArr[1]) != null && lraVar3.h != null && lraVar4.h != null) {
                        rsaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    rsaVar.n1 = z2;
                } else if (rsaVar.n1) {
                    rsaVar.n1 = false;
                    iArr[1] = Math.max(2, hoa.q1);
                    if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (lraVar2 = lraVarArr[1]) != null && lraVar.h != null && lraVar2.h != null) {
                        rsaVar.E1(false);
                    }
                }
                rsaVar.o1 = true;
            }
        }
    }

    public final int O() {
        rsa rsaVar = this.G;
        wqa wqaVar = rsaVar.K;
        int[] iArr = rsaVar.p1;
        if (this == wqaVar) {
            return iArr[0];
        }
        if (rsaVar.C1(this) != -1) {
            return iArr[1];
        }
        return rsaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((bb7) this.s.i.get(i)).f1()));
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
            rsa rsaVar = this.G;
            if (rsaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = mj7.s1(this.s.c).O1().E(rsaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && fh9Var.f == 19) {
            View view = fh9Var.a;
            if (view instanceof usa) {
                usa usaVar = (usa) view;
                usaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    bgb bgbVar = (bgb) arrayList.get(i);
                    usaVar.g0 = false;
                    bb7 bb7Var = bgbVar.L;
                    if (bb7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = bgbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = bgbVar.f;
                        bb7 bb7Var2 = new bb7(this.s.c, tL_storyItem);
                        bgbVar.L = bb7Var2;
                        bb7Var2.m = bgbVar;
                        bb7Var = bb7Var2;
                    }
                    usaVar.k(O(), bb7Var, false);
                    usaVar.e0 = true;
                    usaVar.setReorder(false);
                    usaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    bb7 bb7Var3 = (bb7) this.s.i.get(size);
                    if (bb7Var3 != null && this.s.m(bb7Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    usaVar.g0 = z;
                    rsa rsaVar = this.G;
                    if (!rsaVar.o0() && !usaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    usaVar.setReorder(z2);
                    usaVar.h = rsaVar.u0();
                    usaVar.k(O(), bb7Var3, false);
                    if (rsaVar.F1 && bb7Var3 != null) {
                        SparseArray[] sparseArrayArr = rsaVar.c1;
                        if (bb7.B0(bb7Var3.k) == rsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(bb7Var3.f1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        usaVar.i(z3, true);
                    } else {
                        usaVar.i(false, false);
                    }
                    usaVar.l(this.y, false);
                    return;
                }
                usaVar.g0 = false;
                usaVar.k(O(), null, false);
                usaVar.e0 = true;
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        fh9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof usa) {
            ((usa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public osa(rsa rsaVar, Context context, boolean z) {
        this(rsaVar, context, 0, z);
    }
}
