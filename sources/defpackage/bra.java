package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class bra extends yqa {
    public final ArrayList E;
    public boolean F;
    public final era G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public feb s;
    public final int w;
    public final zqa x;
    public boolean y;

    public bra(defpackage.era r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bra.<init>(era, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        ca7 ca7Var;
        TL_stories.StoryItem storyItem;
        feb febVar = this.s;
        if (febVar == null || i < 0 || i >= febVar.i.size() || (ca7Var = (ca7) this.s.i.get(i)) == null || (storyItem = ca7Var.l) == null) {
            return null;
        }
        return jh6.e0(storyItem.date, true);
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
        feb febVar;
        if (!this.h && (febVar = this.s) != null) {
            if (febVar instanceof zdb) {
                era eraVar = this.G;
                TLRPC.User X1 = li7.s1(eraVar.y1.getCurrentAccount()).X1(Long.valueOf(eraVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < febVar.i.size()) {
                ca7 ca7Var = (ca7) this.s.i.get(i);
                feb febVar2 = this.s;
                if (febVar2.f > 0) {
                    return true;
                }
                return febVar2.m(ca7Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        ypa ypaVar;
        ypa ypaVar2;
        ypa ypaVar3;
        ypa ypaVar4;
        feb febVar = this.s;
        if (febVar != null && !this.h) {
            era eraVar = this.G;
            boolean z = eraVar.o1;
            ypa[] ypaVarArr = eraVar.n0;
            int[] iArr = eraVar.p1;
            if ((!z || (eraVar.n1 && febVar.g() > 1)) && this.s.g() > 0 && !eraVar.w0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (ypaVarArr != null && (ypaVar3 = ypaVarArr[0]) != null && (ypaVar4 = ypaVarArr[1]) != null && ypaVar3.h != null && ypaVar4.h != null) {
                        eraVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    eraVar.n1 = z2;
                } else if (eraVar.n1) {
                    eraVar.n1 = false;
                    iArr[1] = Math.max(2, uma.p1);
                    if (ypaVarArr != null && (ypaVar = ypaVarArr[0]) != null && (ypaVar2 = ypaVarArr[1]) != null && ypaVar.h != null && ypaVar2.h != null) {
                        eraVar.E1(false);
                    }
                }
                eraVar.o1 = true;
            }
        }
    }

    public final int O() {
        era eraVar = this.G;
        jpa jpaVar = eraVar.K;
        int[] iArr = eraVar.p1;
        if (this == jpaVar) {
            return iArr[0];
        }
        if (eraVar.C1(this) != -1) {
            return iArr[1];
        }
        return eraVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((ca7) this.s.i.get(i)).f1()));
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
            era eraVar = this.G;
            if (eraVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = li7.s1(this.s.c).O1().E(eraVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && zf9Var.f == 19) {
            View view = zf9Var.a;
            if (view instanceof hra) {
                hra hraVar = (hra) view;
                hraVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    leb lebVar = (leb) arrayList.get(i);
                    hraVar.g0 = false;
                    ca7 ca7Var = lebVar.L;
                    if (ca7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = lebVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = lebVar.f;
                        ca7 ca7Var2 = new ca7(this.s.c, tL_storyItem);
                        lebVar.L = ca7Var2;
                        ca7Var2.m = lebVar;
                        ca7Var = ca7Var2;
                    }
                    hraVar.k(O(), ca7Var, false);
                    hraVar.e0 = true;
                    hraVar.setReorder(false);
                    hraVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    ca7 ca7Var3 = (ca7) this.s.i.get(size);
                    if (ca7Var3 != null && this.s.m(ca7Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hraVar.g0 = z;
                    era eraVar = this.G;
                    if (!eraVar.o0() && !hraVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    hraVar.setReorder(z2);
                    hraVar.h = eraVar.u0();
                    hraVar.k(O(), ca7Var3, false);
                    if (eraVar.F1 && ca7Var3 != null) {
                        SparseArray[] sparseArrayArr = eraVar.c1;
                        if (ca7.B0(ca7Var3.k) == eraVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(ca7Var3.f1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        hraVar.i(z3, true);
                    } else {
                        hraVar.i(false, false);
                    }
                    hraVar.l(this.y, false);
                    return;
                }
                hraVar.g0 = false;
                hraVar.k(O(), null, false);
                hraVar.e0 = true;
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        zf9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof hra) {
            ((hra) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public bra(era eraVar, Context context, boolean z) {
        this(eraVar, context, 0, z);
    }
}
