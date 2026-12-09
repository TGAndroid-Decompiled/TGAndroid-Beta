package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lq2 implements zkc {
    public final byte a;
    public final xq2 b;

    public lq2(xq2 xq2Var, byte b) {
        this.a = b;
        this.b = xq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        xq2 xq2Var = this.b;
        switch (b) {
            case 0:
                bic bicVar = (bic) obj2;
                xq2Var.z0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    js8.u((FrameLayout) xq2Var.b, xq2Var.H0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                xq2Var.n1.setLoading(false);
                if (tL_error2 != null) {
                    js8.u((FrameLayout) xq2Var.b, xq2Var.H0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    xq2Var.G1 = arrayList;
                    if (arrayList.isEmpty()) {
                        lu2.u(null, 2131751863, new m41((FrameLayout) xq2Var.b, xq2Var.H0), 2131624069, 36);
                        return;
                    }
                    xq2Var.s1.d.h3.O(false);
                    xq2Var.j1.E(2);
                    return;
                } else {
                    return;
                }
            case 3:
                bic bicVar2 = (bic) obj2;
                int i2 = xq2.L1;
                xq2Var.z0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                bic bicVar3 = (bic) obj2;
                int i3 = xq2.L1;
                arrayList2.add(sgc.F(99, Math.min(bm.M(176.0f) + bm.m, (int) (bm.q.y * 0.25f))));
                arrayList2.add(sgc.F(0, bm.M(56.0f)));
                String M0 = kh6.M0(2131751807, null);
                sgc sgcVar = new sgc(39);
                sgcVar.d = 101;
                sgcVar.m = M0;
                sgcVar.A = 0;
                sgcVar.M(xq2Var.m1);
                arrayList2.add(sgcVar);
                arrayList2.add(sgc.C(2, kh6.M0(2131751806, null)));
                fr2 fr2Var = xq2Var.C1;
                if (fr2Var.n && fr2Var.l == 1 && fr2Var.j.size() == 1) {
                    arrayList2.add(sgc.u(3, kh6.M0(2131751862, null)));
                    fr2Var.c(arrayList2);
                    arrayList2.add(sgc.F(5, bm.M(14.33f)));
                } else {
                    int i4 = fr2Var.l;
                    if (i4 > 0) {
                        int i5 = fr2Var.p;
                        if (i4 == i5) {
                            G = kh6.M0(2131751853, null);
                        } else {
                            G = kh6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = jq2.b;
                        sgc L = sgc.L(jq2.class);
                        L.d = 100;
                        L.k = 2131231172;
                        L.m = G;
                        L.o = str;
                        L.C = -66560164762966547L;
                        L.r = true;
                        arrayList2.add(L);
                        arrayList2.add(sgc.F(5, bm.M(14.33f)));
                    }
                }
                uga v = xi7.s1(xq2Var.a).v(xq2Var.k1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(sgc.u(21, kh6.M0(2131751836, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(br2.i((ci7) obj3, xq2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(sgc.F(22, bm.M(12.0f)));
                    }
                    arrayList2.add(sgc.u(23, kh6.M0(2131751833, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(br2.i((ci7) obj4, xq2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(sgc.F(24, bm.M(12.0f)));
                    }
                    arrayList2.add(sgc.u(25, kh6.M0(2131751834, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(br2.i((ci7) obj5, xq2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(sgc.F(26, bm.M(12.0f)));
                    }
                    arrayList2.add(sgc.u(27, kh6.M0(2131751831, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(br2.i((ci7) obj6, xq2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                bic bicVar4 = (bic) obj2;
                int i10 = xq2.L1;
                fr2 fr2Var2 = xq2Var.C1;
                arrayList7.add(sgc.F(99, (int) (bm.q.y * 0.35f)));
                arrayList7.add(sgc.F(0, bm.M(48.0f)));
                if (we2.w(2, xq2Var.l1)) {
                    arrayList7.add(sgc.C(1, bm.G2(bm.Q2(kh6.M0(2131751852, null), -1, 0, new nq2(xq2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(sgc.C(1, kh6.M0(2131751851, null)));
                }
                arrayList7.add(sgc.j(2, xq2Var.B1));
                arrayList7.add(sgc.u(3, kh6.G(fr2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                fr2Var2.c(arrayList7);
                return;
        }
    }
}
