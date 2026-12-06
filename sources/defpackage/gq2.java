package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gq2 implements fkc {
    public final byte a;
    public final sq2 b;

    public gq2(sq2 sq2Var, byte b) {
        this.a = b;
        this.b = sq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        sq2 sq2Var = this.b;
        switch (b) {
            case 0:
                hhc hhcVar = (hhc) obj2;
                sq2Var.z0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    er8.u((FrameLayout) sq2Var.b, sq2Var.H0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                sq2Var.n1.setLoading(false);
                if (tL_error2 != null) {
                    er8.u((FrameLayout) sq2Var.b, sq2Var.H0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    sq2Var.G1 = arrayList;
                    if (arrayList.isEmpty()) {
                        gu2.u(null, 2131751863, new h41((FrameLayout) sq2Var.b, sq2Var.H0), 2131624069, 36);
                        return;
                    }
                    sq2Var.s1.d.h3.O(false);
                    sq2Var.j1.E(2);
                    return;
                } else {
                    return;
                }
            case 3:
                hhc hhcVar2 = (hhc) obj2;
                int i2 = sq2.L1;
                sq2Var.z0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                hhc hhcVar3 = (hhc) obj2;
                int i3 = sq2.L1;
                arrayList2.add(yfc.F(99, Math.min(ul.M(176.0f) + ul.m, (int) (ul.q.y * 0.25f))));
                arrayList2.add(yfc.F(0, ul.M(56.0f)));
                String M0 = fg6.M0(2131751807, null);
                yfc yfcVar = new yfc(39);
                yfcVar.d = 101;
                yfcVar.m = M0;
                yfcVar.A = 0;
                yfcVar.M(sq2Var.m1);
                arrayList2.add(yfcVar);
                arrayList2.add(yfc.C(2, fg6.M0(2131751806, null)));
                ar2 ar2Var = sq2Var.C1;
                if (ar2Var.n && ar2Var.l == 1 && ar2Var.j.size() == 1) {
                    arrayList2.add(yfc.u(3, fg6.M0(2131751862, null)));
                    ar2Var.c(arrayList2);
                    arrayList2.add(yfc.F(5, ul.M(14.33f)));
                } else {
                    int i4 = ar2Var.l;
                    if (i4 > 0) {
                        int i5 = ar2Var.p;
                        if (i4 == i5) {
                            G = fg6.M0(2131751853, null);
                        } else {
                            G = fg6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = eq2.b;
                        yfc L = yfc.L(eq2.class);
                        L.d = 100;
                        L.k = 2131231172;
                        L.m = G;
                        L.o = str;
                        L.C = -66560164762966547L;
                        L.r = true;
                        arrayList2.add(L);
                        arrayList2.add(yfc.F(5, ul.M(14.33f)));
                    }
                }
                z6d v = qh7.s1(sq2Var.a).v(sq2Var.k1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(yfc.u(21, fg6.M0(2131751836, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(wq2.i((vg7) obj3, sq2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(yfc.F(22, ul.M(12.0f)));
                    }
                    arrayList2.add(yfc.u(23, fg6.M0(2131751833, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(wq2.i((vg7) obj4, sq2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(yfc.F(24, ul.M(12.0f)));
                    }
                    arrayList2.add(yfc.u(25, fg6.M0(2131751834, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(wq2.i((vg7) obj5, sq2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(yfc.F(26, ul.M(12.0f)));
                    }
                    arrayList2.add(yfc.u(27, fg6.M0(2131751831, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(wq2.i((vg7) obj6, sq2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                hhc hhcVar4 = (hhc) obj2;
                int i10 = sq2.L1;
                ar2 ar2Var2 = sq2Var.C1;
                arrayList7.add(yfc.F(99, (int) (ul.q.y * 0.35f)));
                arrayList7.add(yfc.F(0, ul.M(48.0f)));
                if (se2.w(2, sq2Var.l1)) {
                    arrayList7.add(yfc.C(1, ul.F2(ul.P2(fg6.M0(2131751852, null), -1, 0, new iq2(sq2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(yfc.C(1, fg6.M0(2131751851, null)));
                }
                arrayList7.add(yfc.j(2, sq2Var.B1));
                arrayList7.add(yfc.u(3, fg6.G(ar2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                ar2Var2.c(arrayList7);
                return;
        }
    }
}
