package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kq2 implements qkc {
    public final byte a;
    public final wq2 b;

    public kq2(wq2 wq2Var, byte b) {
        this.a = b;
        this.b = wq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        wq2 wq2Var = this.b;
        switch (b) {
            case 0:
                rhc rhcVar = (rhc) obj2;
                wq2Var.z0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    zr8.u((FrameLayout) wq2Var.b, wq2Var.H0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                wq2Var.n1.setLoading(false);
                if (tL_error2 != null) {
                    zr8.u((FrameLayout) wq2Var.b, wq2Var.H0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    wq2Var.G1 = arrayList;
                    if (arrayList.isEmpty()) {
                        ku2.u(null, 2131751864, new m41((FrameLayout) wq2Var.b, wq2Var.H0), 2131624069, 36);
                        return;
                    }
                    wq2Var.s1.d.h3.O(false);
                    wq2Var.j1.C(2);
                    return;
                } else {
                    return;
                }
            case 3:
                rhc rhcVar2 = (rhc) obj2;
                int i2 = wq2.L1;
                wq2Var.z0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                rhc rhcVar3 = (rhc) obj2;
                int i3 = wq2.L1;
                arrayList2.add(ggc.F(99, Math.min(am.M(176.0f) + am.m, (int) (am.q.y * 0.25f))));
                arrayList2.add(ggc.F(0, am.M(56.0f)));
                String M0 = jh6.M0(2131751808, null);
                ggc ggcVar = new ggc(39);
                ggcVar.d = 101;
                ggcVar.m = M0;
                ggcVar.A = 0;
                ggcVar.M(wq2Var.m1);
                arrayList2.add(ggcVar);
                arrayList2.add(ggc.C(2, jh6.M0(2131751807, null)));
                er2 er2Var = wq2Var.C1;
                if (er2Var.n && er2Var.l == 1 && er2Var.j.size() == 1) {
                    arrayList2.add(ggc.u(3, jh6.M0(2131751863, null)));
                    er2Var.c(arrayList2);
                    arrayList2.add(ggc.F(5, am.M(14.33f)));
                } else {
                    int i4 = er2Var.l;
                    if (i4 > 0) {
                        int i5 = er2Var.p;
                        if (i4 == i5) {
                            G = jh6.M0(2131751854, null);
                        } else {
                            G = jh6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = iq2.b;
                        ggc L = ggc.L(iq2.class);
                        L.d = 100;
                        L.k = 2131231172;
                        L.m = G;
                        L.o = str;
                        L.C = -66560164762966547L;
                        L.r = true;
                        arrayList2.add(L);
                        arrayList2.add(ggc.F(5, am.M(14.33f)));
                    }
                }
                mga v = li7.s1(wq2Var.a).v(wq2Var.k1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(ggc.u(21, jh6.M0(2131751837, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(ar2.i((ph7) obj3, wq2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(ggc.F(22, am.M(12.0f)));
                    }
                    arrayList2.add(ggc.u(23, jh6.M0(2131751834, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(ar2.i((ph7) obj4, wq2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(ggc.F(24, am.M(12.0f)));
                    }
                    arrayList2.add(ggc.u(25, jh6.M0(2131751835, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(ar2.i((ph7) obj5, wq2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(ggc.F(26, am.M(12.0f)));
                    }
                    arrayList2.add(ggc.u(27, jh6.M0(2131751832, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(ar2.i((ph7) obj6, wq2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                rhc rhcVar4 = (rhc) obj2;
                int i10 = wq2.L1;
                er2 er2Var2 = wq2Var.C1;
                arrayList7.add(ggc.F(99, (int) (am.q.y * 0.35f)));
                arrayList7.add(ggc.F(0, am.M(48.0f)));
                if (ve2.w(2, wq2Var.l1)) {
                    arrayList7.add(ggc.C(1, am.G2(am.Q2(jh6.M0(2131751853, null), -1, 0, new mq2(wq2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(ggc.C(1, jh6.M0(2131751852, null)));
                }
                arrayList7.add(ggc.j(2, wq2Var.B1));
                arrayList7.add(ggc.u(3, jh6.G(er2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                er2Var2.c(arrayList7);
                return;
        }
    }
}
