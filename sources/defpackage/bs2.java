package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bs2 implements rvc {
    public final byte a;
    public final ns2 b;

    public bs2(ns2 ns2Var, byte b) {
        this.a = b;
        this.b = ns2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        ns2 ns2Var = this.b;
        switch (b) {
            case 0:
                ksc kscVar = (ksc) obj2;
                ns2Var.y0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    wz8.v((FrameLayout) ns2Var.b, ns2Var.K0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ns2Var.q1.setLoading(false);
                if (tL_error2 != null) {
                    wz8.v((FrameLayout) ns2Var.b, ns2Var.K0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    ns2Var.J1 = arrayList;
                    if (arrayList.isEmpty()) {
                        xv2.v(null, 2131751864, new d51((FrameLayout) ns2Var.b, ns2Var.K0), 2131624083, 36);
                        return;
                    }
                    ns2Var.v1.d.k3.O(false);
                    ns2Var.m1.E(2);
                    return;
                } else {
                    return;
                }
            case 3:
                ksc kscVar2 = (ksc) obj2;
                int i2 = ns2.O1;
                ns2Var.y0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                ksc kscVar3 = (ksc) obj2;
                int i3 = ns2.O1;
                arrayList2.add(zqc.G(99, Math.min(cm.M(176.0f) + cm.m, (int) (cm.q.y * 0.25f))));
                arrayList2.add(zqc.G(0, cm.M(56.0f)));
                String M0 = on6.M0(2131751808, null);
                zqc zqcVar = new zqc(39);
                zqcVar.d = 101;
                zqcVar.m = M0;
                zqcVar.A = 0;
                zqcVar.N(ns2Var.p1);
                arrayList2.add(zqcVar);
                arrayList2.add(zqc.D(2, on6.M0(2131751807, null)));
                vs2 vs2Var = ns2Var.F1;
                if (vs2Var.n && vs2Var.l == 1 && vs2Var.j.size() == 1) {
                    arrayList2.add(zqc.u(3, on6.M0(2131751863, null)));
                    vs2Var.c(arrayList2);
                    arrayList2.add(zqc.G(5, cm.M(14.33f)));
                } else {
                    int i4 = vs2Var.l;
                    if (i4 > 0) {
                        int i5 = vs2Var.p;
                        if (i4 == i5) {
                            G = on6.M0(2131751854, null);
                        } else {
                            G = on6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = zr2.b;
                        zqc M = zqc.M(zr2.class);
                        M.d = 100;
                        M.k = 2131231172;
                        M.m = G;
                        M.o = str;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(zqc.G(5, cm.M(14.33f)));
                    }
                }
                zpa v = ep7.s1(ns2Var.a).v(ns2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(zqc.u(21, on6.M0(2131751837, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(rs2.i((jo7) obj3, ns2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(zqc.G(22, cm.M(12.0f)));
                    }
                    arrayList2.add(zqc.u(23, on6.M0(2131751834, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(rs2.i((jo7) obj4, ns2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(zqc.G(24, cm.M(12.0f)));
                    }
                    arrayList2.add(zqc.u(25, on6.M0(2131751835, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(rs2.i((jo7) obj5, ns2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(zqc.G(26, cm.M(12.0f)));
                    }
                    arrayList2.add(zqc.u(27, on6.M0(2131751832, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(rs2.i((jo7) obj6, ns2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                ksc kscVar4 = (ksc) obj2;
                int i10 = ns2.O1;
                vs2 vs2Var2 = ns2Var.F1;
                arrayList7.add(zqc.G(99, (int) (cm.q.y * 0.35f)));
                arrayList7.add(zqc.G(0, cm.M(48.0f)));
                if (dg2.w(2, ns2Var.o1)) {
                    arrayList7.add(zqc.D(1, cm.G2(cm.Q2(on6.M0(2131751853, null), -1, 0, new ds2(ns2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(zqc.D(1, on6.M0(2131751852, null)));
                }
                arrayList7.add(zqc.j(2, ns2Var.E1));
                arrayList7.add(zqc.u(3, on6.G(vs2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                vs2Var2.c(arrayList7);
                return;
        }
    }
}
