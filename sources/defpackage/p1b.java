package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class p1b extends m1b {
    public final ArrayList H;
    public boolean I;
    public final s1b J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public fpb s;
    public final int w;
    public final n1b x;
    public boolean y;

    public p1b(defpackage.s1b r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p1b.<init>(s1b, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        vh7 vh7Var;
        TL_stories.StoryItem storyItem;
        fpb fpbVar = this.s;
        if (fpbVar == null || i < 0 || i >= fpbVar.i.size() || (vh7Var = (vh7) this.s.i.get(i)) == null || (storyItem = vh7Var.l) == null) {
            return null;
        }
        return qo6.e0(storyItem.date, true);
    }

    @Override
    public final void I() {
        int i;
        if (this.h) {
            i = 9;
        } else {
            i = 8;
        }
        this.J.t1(i, true);
    }

    public final boolean M(int i) {
        fpb fpbVar;
        if (!this.h && (fpbVar = this.s) != null) {
            if (fpbVar instanceof zob) {
                s1b s1bVar = this.J;
                TLRPC.User b2 = kq7.w1(s1bVar.k1.getCurrentAccount()).b2(Long.valueOf(s1bVar.c1));
                if (b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < fpbVar.i.size()) {
                vh7 vh7Var = (vh7) this.s.i.get(i);
                fpb fpbVar2 = this.s;
                if (fpbVar2.f > 0) {
                    return true;
                }
                return fpbVar2.m(vh7Var.i1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        o0b o0bVar;
        o0b o0bVar2;
        o0b o0bVar3;
        o0b o0bVar4;
        fpb fpbVar = this.s;
        if (fpbVar != null && !this.h) {
            s1b s1bVar = this.J;
            boolean z = s1bVar.e1;
            o0b[] o0bVarArr = s1bVar.b0;
            int[] iArr = s1bVar.f1;
            if ((!z || (s1bVar.d1 && fpbVar.g() > 1)) && this.s.g() > 0 && !s1bVar.y0()) {
                s1bVar.w();
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (o0bVarArr != null && (o0bVar3 = o0bVarArr[0]) != null && (o0bVar4 = o0bVarArr[1]) != null && o0bVar3.h != null && o0bVar4.h != null) {
                        s1bVar.D1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    s1bVar.d1 = z2;
                } else if (s1bVar.d1) {
                    s1bVar.d1 = false;
                    iArr[1] = Math.max(2, pxa.q1);
                    if (o0bVarArr != null && (o0bVar = o0bVarArr[0]) != null && (o0bVar2 = o0bVarArr[1]) != null && o0bVar.h != null && o0bVar2.h != null) {
                        s1bVar.D1(false);
                    }
                }
                s1bVar.e1 = true;
            }
        }
    }

    public final int O() {
        s1b s1bVar = this.J;
        if (this == s1bVar.n) {
            return s1bVar.f1[0];
        }
        return s1bVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((vh7) this.s.i.get(i)).i1()));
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
        if (!this.s.l() || !this.J.f0()) {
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
            s1b s1bVar = this.J;
            if (s1bVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = kq7.w1(this.s.c).S1().E(s1bVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && pp9Var.f == 19) {
            View view = pp9Var.a;
            if (view instanceof v1b) {
                v1b v1bVar = (v1b) view;
                v1bVar.h0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    mpb mpbVar = (mpb) arrayList.get(i);
                    v1bVar.j0 = false;
                    vh7 vh7Var = mpbVar.O;
                    if (vh7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = mpbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = mpbVar.f;
                        vh7 vh7Var2 = new vh7(this.s.c, tL_storyItem);
                        mpbVar.O = vh7Var2;
                        vh7Var2.m = mpbVar;
                        vh7Var = vh7Var2;
                    }
                    v1bVar.k(O(), vh7Var, false);
                    v1bVar.h0 = true;
                    v1bVar.setReorder(false);
                    v1bVar.j(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    vh7 vh7Var3 = (vh7) this.s.i.get(size);
                    if (vh7Var3 != null && this.s.m(vh7Var3.i1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v1bVar.j0 = z;
                    s1b s1bVar = this.J;
                    if (!s1bVar.o0() && !v1bVar.j0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    v1bVar.setReorder(z2);
                    v1bVar.h = s1bVar.w0();
                    v1bVar.k(O(), vh7Var3, false);
                    if (s1bVar.r1 && vh7Var3 != null) {
                        SparseArray[] sparseArrayArr = s1bVar.S0;
                        if (vh7.E0(vh7Var3.k) == s1bVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(vh7Var3.i1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        v1bVar.j(z3, true);
                    } else {
                        v1bVar.j(false, false);
                    }
                    v1bVar.l(this.y, false);
                    return;
                }
                v1bVar.j0 = false;
                v1bVar.k(O(), null, false);
                v1bVar.h0 = true;
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        pp9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof v1b) {
            ((v1b) view).h0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }
}
