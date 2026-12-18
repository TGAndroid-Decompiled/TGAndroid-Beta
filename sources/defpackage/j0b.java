package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class j0b extends g0b {
    public final ArrayList H;
    public boolean I;
    public final m0b J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public onb s;
    public final int w;
    public final h0b x;
    public boolean y;

    public j0b(defpackage.m0b r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0b.<init>(m0b, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        ug7 ug7Var;
        TL_stories.StoryItem storyItem;
        onb onbVar = this.s;
        if (onbVar == null || i < 0 || i >= onbVar.i.size() || (ug7Var = (ug7) this.s.i.get(i)) == null || (storyItem = ug7Var.l) == null) {
            return null;
        }
        return on6.e0(storyItem.date, true);
    }

    @Override
    public final void I() {
        int i;
        if (this.h) {
            i = 9;
        } else {
            i = 8;
        }
        this.J.s1(i, true);
    }

    public final boolean M(int i) {
        onb onbVar;
        if (!this.h && (onbVar = this.s) != null) {
            if (onbVar instanceof inb) {
                m0b m0bVar = this.J;
                TLRPC.User X1 = ep7.s1(m0bVar.i1.getCurrentAccount()).X1(Long.valueOf(m0bVar.a1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < onbVar.i.size()) {
                ug7 ug7Var = (ug7) this.s.i.get(i);
                onb onbVar2 = this.s;
                if (onbVar2.f > 0) {
                    return true;
                }
                return onbVar2.m(ug7Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        hza hzaVar;
        hza hzaVar2;
        hza hzaVar3;
        hza hzaVar4;
        onb onbVar = this.s;
        if (onbVar != null && !this.h) {
            m0b m0bVar = this.J;
            boolean z = m0bVar.c1;
            hza[] hzaVarArr = m0bVar.b0;
            int[] iArr = m0bVar.d1;
            if ((!z || (m0bVar.b1 && onbVar.g() > 1)) && this.s.g() > 0 && !m0bVar.x0()) {
                m0bVar.w();
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (hzaVarArr != null && (hzaVar3 = hzaVarArr[0]) != null && (hzaVar4 = hzaVarArr[1]) != null && hzaVar3.h != null && hzaVar4.h != null) {
                        m0bVar.C1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    m0bVar.b1 = z2;
                } else if (m0bVar.b1) {
                    m0bVar.b1 = false;
                    iArr[1] = Math.max(2, hwa.q1);
                    if (hzaVarArr != null && (hzaVar = hzaVarArr[0]) != null && (hzaVar2 = hzaVarArr[1]) != null && hzaVar.h != null && hzaVar2.h != null) {
                        m0bVar.C1(false);
                    }
                }
                m0bVar.c1 = true;
            }
        }
    }

    public final int O() {
        m0b m0bVar = this.J;
        if (this == m0bVar.n) {
            return m0bVar.d1[0];
        }
        return m0bVar.d1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((ug7) this.s.i.get(i)).f1()));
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
        if (!this.s.l() || !this.J.e0()) {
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
            m0b m0bVar = this.J;
            if (m0bVar.n0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ep7.s1(this.s.c).O1().E(m0bVar.a1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && co9Var.f == 19) {
            View view = co9Var.a;
            if (view instanceof p0b) {
                p0b p0bVar = (p0b) view;
                p0bVar.h0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    unb unbVar = (unb) arrayList.get(i);
                    p0bVar.j0 = false;
                    ug7 ug7Var = unbVar.O;
                    if (ug7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = unbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = unbVar.f;
                        ug7 ug7Var2 = new ug7(this.s.c, tL_storyItem);
                        unbVar.O = ug7Var2;
                        ug7Var2.m = unbVar;
                        ug7Var = ug7Var2;
                    }
                    p0bVar.k(O(), ug7Var, false);
                    p0bVar.h0 = true;
                    p0bVar.setReorder(false);
                    p0bVar.j(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    ug7 ug7Var3 = (ug7) this.s.i.get(size);
                    if (ug7Var3 != null && this.s.m(ug7Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    p0bVar.j0 = z;
                    m0b m0bVar = this.J;
                    if (!m0bVar.n0() && !p0bVar.j0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    p0bVar.setReorder(z2);
                    p0bVar.h = m0bVar.v0();
                    p0bVar.k(O(), ug7Var3, false);
                    if (m0bVar.p1 && ug7Var3 != null) {
                        SparseArray[] sparseArrayArr = m0bVar.Q0;
                        if (ug7.B0(ug7Var3.k) == m0bVar.a1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(ug7Var3.f1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        p0bVar.j(z3, true);
                    } else {
                        p0bVar.j(false, false);
                    }
                    p0bVar.l(this.y, false);
                    return;
                }
                p0bVar.j0 = false;
                p0bVar.k(O(), null, false);
                p0bVar.h0 = true;
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        co9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof p0b) {
            ((p0b) view).h0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }
}
