package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bq2 implements iic {
    public final byte a;
    public final nq2 b;

    public bq2(nq2 nq2Var, byte b) {
        this.a = b;
        this.b = nq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        nq2 nq2Var = this.b;
        switch (b) {
            case 0:
                kfc kfcVar = (kfc) obj2;
                nq2Var.z0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    np8.u((FrameLayout) nq2Var.b, nq2Var.H0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                nq2Var.n1.setLoading(false);
                if (tL_error2 != null) {
                    np8.u((FrameLayout) nq2Var.b, nq2Var.H0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    nq2Var.G1 = arrayList;
                    if (arrayList.isEmpty()) {
                        wt2.v(null, 2131751862, new b41((FrameLayout) nq2Var.b, nq2Var.H0), 2131624068, 36);
                        return;
                    }
                    nq2Var.s1.d.g3.O(false);
                    nq2Var.j1.D(2);
                    return;
                } else {
                    return;
                }
            case 3:
                kfc kfcVar2 = (kfc) obj2;
                int i2 = nq2.L1;
                nq2Var.z0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                kfc kfcVar3 = (kfc) obj2;
                int i3 = nq2.L1;
                arrayList2.add(bec.F(99, Math.min(ol.M(176.0f) + ol.m, (int) (ol.q.y * 0.25f))));
                arrayList2.add(bec.F(0, ol.M(56.0f)));
                String M0 = of6.M0(2131751806, null);
                bec becVar = new bec(39);
                becVar.d = 101;
                becVar.m = M0;
                becVar.A = 0;
                becVar.M(nq2Var.m1);
                arrayList2.add(becVar);
                arrayList2.add(bec.C(2, of6.M0(2131751805, null)));
                vq2 vq2Var = nq2Var.C1;
                if (vq2Var.n && vq2Var.l == 1 && vq2Var.j.size() == 1) {
                    arrayList2.add(bec.u(3, of6.M0(2131751861, null)));
                    vq2Var.c(arrayList2);
                    arrayList2.add(bec.F(5, ol.M(14.33f)));
                } else {
                    int i4 = vq2Var.l;
                    if (i4 > 0) {
                        int i5 = vq2Var.p;
                        if (i4 == i5) {
                            G = of6.M0(2131751852, null);
                        } else {
                            G = of6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = zp2.b;
                        bec L = bec.L(zp2.class);
                        L.d = 100;
                        L.k = 2131231172;
                        L.m = G;
                        L.o = str;
                        L.C = -66560164762966547L;
                        L.r = true;
                        arrayList2.add(L);
                        arrayList2.add(bec.F(5, ol.M(14.33f)));
                    }
                }
                c5d v = yg7.s1(nq2Var.a).v(nq2Var.k1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(bec.u(21, of6.M0(2131751835, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(rq2.i((dg7) obj3, nq2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(bec.F(22, ol.M(12.0f)));
                    }
                    arrayList2.add(bec.u(23, of6.M0(2131751832, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(rq2.i((dg7) obj4, nq2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(bec.F(24, ol.M(12.0f)));
                    }
                    arrayList2.add(bec.u(25, of6.M0(2131751833, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(rq2.i((dg7) obj5, nq2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(bec.F(26, ol.M(12.0f)));
                    }
                    arrayList2.add(bec.u(27, of6.M0(2131751830, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(rq2.i((dg7) obj6, nq2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                kfc kfcVar4 = (kfc) obj2;
                int i10 = nq2.L1;
                vq2 vq2Var2 = nq2Var.C1;
                arrayList7.add(bec.F(99, (int) (ol.q.y * 0.35f)));
                arrayList7.add(bec.F(0, ol.M(48.0f)));
                if (ne2.w(2, nq2Var.l1)) {
                    arrayList7.add(bec.C(1, ol.E2(ol.O2(of6.M0(2131751851, null), -1, 0, new dq2(nq2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(bec.C(1, of6.M0(2131751850, null)));
                }
                arrayList7.add(bec.j(2, nq2Var.B1));
                arrayList7.add(bec.u(3, of6.G(vq2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                vq2Var2.c(arrayList7);
                return;
        }
    }
}
