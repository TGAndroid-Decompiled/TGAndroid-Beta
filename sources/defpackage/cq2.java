package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cq2 implements jic {
    public final byte a;
    public final oq2 b;

    public cq2(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                lfc lfcVar = (lfc) obj2;
                oq2Var.z0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    op8.u((FrameLayout) oq2Var.b, oq2Var.H0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                oq2Var.n1.setLoading(false);
                if (tL_error2 != null) {
                    op8.u((FrameLayout) oq2Var.b, oq2Var.H0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    oq2Var.G1 = arrayList;
                    if (arrayList.isEmpty()) {
                        zt2.v(null, 2131751862, new c41((FrameLayout) oq2Var.b, oq2Var.H0), 2131624068, 36);
                        return;
                    }
                    oq2Var.s1.d.g3.O(false);
                    oq2Var.j1.D(2);
                    return;
                } else {
                    return;
                }
            case 3:
                lfc lfcVar2 = (lfc) obj2;
                int i2 = oq2.L1;
                oq2Var.z0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                lfc lfcVar3 = (lfc) obj2;
                int i3 = oq2.L1;
                arrayList2.add(cec.F(99, Math.min(pl.M(176.0f) + pl.m, (int) (pl.q.y * 0.25f))));
                arrayList2.add(cec.F(0, pl.M(56.0f)));
                String M0 = qf6.M0(2131751806, null);
                cec cecVar = new cec(39);
                cecVar.d = 101;
                cecVar.m = M0;
                cecVar.A = 0;
                cecVar.M(oq2Var.m1);
                arrayList2.add(cecVar);
                arrayList2.add(cec.C(2, qf6.M0(2131751805, null)));
                wq2 wq2Var = oq2Var.C1;
                if (wq2Var.n && wq2Var.l == 1 && wq2Var.j.size() == 1) {
                    arrayList2.add(cec.u(3, qf6.M0(2131751861, null)));
                    wq2Var.c(arrayList2);
                    arrayList2.add(cec.F(5, pl.M(14.33f)));
                } else {
                    int i4 = wq2Var.l;
                    if (i4 > 0) {
                        int i5 = wq2Var.p;
                        if (i4 == i5) {
                            G = qf6.M0(2131751852, null);
                        } else {
                            G = qf6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = aq2.b;
                        cec L = cec.L(aq2.class);
                        L.d = 100;
                        L.k = 2131231172;
                        L.m = G;
                        L.o = str;
                        L.C = -66560164762966547L;
                        L.r = true;
                        arrayList2.add(L);
                        arrayList2.add(cec.F(5, pl.M(14.33f)));
                    }
                }
                d5d v = ah7.s1(oq2Var.a).v(oq2Var.k1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(cec.u(21, qf6.M0(2131751835, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(sq2.i((fg7) obj3, oq2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(cec.F(22, pl.M(12.0f)));
                    }
                    arrayList2.add(cec.u(23, qf6.M0(2131751832, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(sq2.i((fg7) obj4, oq2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(cec.F(24, pl.M(12.0f)));
                    }
                    arrayList2.add(cec.u(25, qf6.M0(2131751833, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(sq2.i((fg7) obj5, oq2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(cec.F(26, pl.M(12.0f)));
                    }
                    arrayList2.add(cec.u(27, qf6.M0(2131751830, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(sq2.i((fg7) obj6, oq2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                lfc lfcVar4 = (lfc) obj2;
                int i10 = oq2.L1;
                wq2 wq2Var2 = oq2Var.C1;
                arrayList7.add(cec.F(99, (int) (pl.q.y * 0.35f)));
                arrayList7.add(cec.F(0, pl.M(48.0f)));
                if (oe2.w(2, oq2Var.l1)) {
                    arrayList7.add(cec.C(1, pl.F2(pl.P2(qf6.M0(2131751851, null), -1, 0, new eq2(oq2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(cec.C(1, qf6.M0(2131751850, null)));
                }
                arrayList7.add(cec.j(2, oq2Var.B1));
                arrayList7.add(cec.u(3, qf6.G(wq2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                wq2Var2.c(arrayList7);
                return;
        }
    }
}
