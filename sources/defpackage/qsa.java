package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class qsa extends nsa {
    public final ArrayList E;
    public boolean F;
    public final tsa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public xfb s;
    public final int w;
    public final osa x;
    public boolean y;

    public qsa(defpackage.tsa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.<init>(tsa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        db7 db7Var;
        TL_stories.StoryItem storyItem;
        xfb xfbVar = this.s;
        if (xfbVar == null || i < 0 || i >= xfbVar.i.size() || (db7Var = (db7) this.s.i.get(i)) == null || (storyItem = db7Var.l) == null) {
            return null;
        }
        return ki6.e0(storyItem.date, true);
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
        xfb xfbVar;
        if (!this.h && (xfbVar = this.s) != null) {
            if (xfbVar instanceof rfb) {
                tsa tsaVar = this.G;
                TLRPC.User X1 = oj7.s1(tsaVar.y1.getCurrentAccount()).X1(Long.valueOf(tsaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < xfbVar.i.size()) {
                db7 db7Var = (db7) this.s.i.get(i);
                xfb xfbVar2 = this.s;
                if (xfbVar2.f > 0) {
                    return true;
                }
                return xfbVar2.m(db7Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        nra nraVar;
        nra nraVar2;
        nra nraVar3;
        nra nraVar4;
        xfb xfbVar = this.s;
        if (xfbVar != null && !this.h) {
            tsa tsaVar = this.G;
            boolean z = tsaVar.o1;
            nra[] nraVarArr = tsaVar.n0;
            int[] iArr = tsaVar.p1;
            if ((!z || (tsaVar.n1 && xfbVar.g() > 1)) && this.s.g() > 0 && !tsaVar.w0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (nraVarArr != null && (nraVar3 = nraVarArr[0]) != null && (nraVar4 = nraVarArr[1]) != null && nraVar3.h != null && nraVar4.h != null) {
                        tsaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    tsaVar.n1 = z2;
                } else if (tsaVar.n1) {
                    tsaVar.n1 = false;
                    iArr[1] = Math.max(2, joa.q1);
                    if (nraVarArr != null && (nraVar = nraVarArr[0]) != null && (nraVar2 = nraVarArr[1]) != null && nraVar.h != null && nraVar2.h != null) {
                        tsaVar.E1(false);
                    }
                }
                tsaVar.o1 = true;
            }
        }
    }

    public final int O() {
        tsa tsaVar = this.G;
        yqa yqaVar = tsaVar.K;
        int[] iArr = tsaVar.p1;
        if (this == yqaVar) {
            return iArr[0];
        }
        if (tsaVar.C1(this) != -1) {
            return iArr[1];
        }
        return tsaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((db7) this.s.i.get(i)).f1()));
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
            tsa tsaVar = this.G;
            if (tsaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = oj7.s1(this.s.c).O1().E(tsaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && hh9Var.f == 19) {
            View view = hh9Var.a;
            if (view instanceof wsa) {
                wsa wsaVar = (wsa) view;
                wsaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    dgb dgbVar = (dgb) arrayList.get(i);
                    wsaVar.g0 = false;
                    db7 db7Var = dgbVar.L;
                    if (db7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = dgbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = dgbVar.f;
                        db7 db7Var2 = new db7(this.s.c, tL_storyItem);
                        dgbVar.L = db7Var2;
                        db7Var2.m = dgbVar;
                        db7Var = db7Var2;
                    }
                    wsaVar.k(O(), db7Var, false);
                    wsaVar.e0 = true;
                    wsaVar.setReorder(false);
                    wsaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    db7 db7Var3 = (db7) this.s.i.get(size);
                    if (db7Var3 != null && this.s.m(db7Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wsaVar.g0 = z;
                    tsa tsaVar = this.G;
                    if (!tsaVar.o0() && !wsaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    wsaVar.setReorder(z2);
                    wsaVar.h = tsaVar.u0();
                    wsaVar.k(O(), db7Var3, false);
                    if (tsaVar.F1 && db7Var3 != null) {
                        SparseArray[] sparseArrayArr = tsaVar.c1;
                        if (db7.B0(db7Var3.k) == tsaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(db7Var3.f1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wsaVar.i(z3, true);
                    } else {
                        wsaVar.i(false, false);
                    }
                    wsaVar.l(this.y, false);
                    return;
                }
                wsaVar.g0 = false;
                wsaVar.k(O(), null, false);
                wsaVar.e0 = true;
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        hh9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof wsa) {
            ((wsa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public qsa(tsa tsaVar, Context context, boolean z) {
        this(tsaVar, context, 0, z);
    }
}
