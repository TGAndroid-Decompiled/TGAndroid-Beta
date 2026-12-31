package defpackage;

import java.util.ArrayList;
public final class g implements yjf {
    public final byte a;
    public final a1 b;

    public g(a1 a1Var, byte b) {
        this.a = b;
        this.b = a1Var;
    }

    @Override
    public final void a(Object obj) {
        int f;
        byte b = this.a;
        int i = 0;
        a1 a1Var = this.b;
        switch (b) {
            case 0:
                ikb ikbVar = (ikb) obj;
                z0 z0Var = a1Var.t2;
                wj5 wj5Var = a1Var.x2;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                if (ikbVar instanceof t0) {
                    z0Var.d(ikbVar, true);
                    a1Var.P2.O(true);
                    pm.i3(new a(a1Var, (byte) 3), 150L);
                    return;
                } else if (ikbVar == null) {
                    ArrayList arrayList = a1Var.q2.b;
                    int i2 = 0;
                    while (i < arrayList.size()) {
                        if (arrayList.get(i) instanceof kkb) {
                            i2++;
                        }
                        i++;
                    }
                    int i3 = i2 + 1;
                    boolean p = zhf.h(a1Var.a).p();
                    int i4 = a1Var.a;
                    if (p) {
                        f = gg7.w1(i4).r4.l0.f();
                    } else {
                        f = gg7.w1(i4).r4.k0.f();
                    }
                    if (i3 > f) {
                        a1.n1(new j41(a1Var.C2, a1Var.K0), a1Var.a);
                        return;
                    }
                    r0 r0Var = new r0(a1Var.getContext(), a1Var.K0);
                    r0Var.e2 = new g(a1Var, (byte) 1);
                    r0Var.show();
                    return;
                } else if (z0Var.getSelectedTone() == ikbVar) {
                    if (a1Var.W2 || a1Var.W1) {
                        a1Var.W0();
                    }
                    z0Var.c(-1, true);
                    a1Var.W1 = false;
                    a1Var.X1 = null;
                    a1Var.Y1 = null;
                    a1Var.X2[1] = null;
                    if (a1Var.d1() && qd.b(a1Var.a, a1Var.f2) != null) {
                        qd.e(a1Var.a, a1Var.f2, null);
                        fw1 fw1Var = a1Var.S2;
                        if (fw1Var != null) {
                            fw1Var.run();
                        }
                    }
                    a1Var.p1(true);
                    a1Var.h1();
                    a1Var.P2.O(true);
                    return;
                } else {
                    z0Var.d(ikbVar, true);
                    a1Var.h1();
                    a1Var.P2.O(true);
                    return;
                }
            case 1:
                ikb ikbVar2 = (ikb) obj;
                a1Var.q2.b.add(0, ikbVar2);
                a1Var.r1();
                new j41(a1Var.C2, a1Var.K0).p(ikbVar2.emoji_id, rf6.a0(null, null, 2131754953, ikbVar2.title), rf6.M0(2131754954, null)).j();
                return;
            case 2:
                ikb ikbVar3 = (ikb) obj;
                if (ikbVar3 instanceof kkb) {
                    td tdVar = a1Var.q2;
                    kkb kkbVar = (kkb) ikbVar3;
                    ArrayList arrayList2 = tdVar.b;
                    while (true) {
                        if (i < arrayList2.size()) {
                            if ((arrayList2.get(i) instanceof kkb) && ((kkb) arrayList2.get(i)).id == kkbVar.id) {
                                arrayList2.set(i, kkbVar);
                                tdVar.c();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                a1Var.r1();
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                z0 z0Var2 = a1Var.s2;
                if (z0Var2.getSelectedTab() != intValue) {
                    wj5 wj5Var2 = a1Var.x2;
                    if (wj5Var2 != null) {
                        wj5Var2.f(true);
                    }
                    z0Var2.c(intValue, true);
                    a1Var.h1();
                    a1Var.P2.O(true);
                    return;
                }
                return;
        }
    }
}
