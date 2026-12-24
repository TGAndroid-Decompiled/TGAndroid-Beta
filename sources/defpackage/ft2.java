package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ft2 implements dyc {
    public final byte a;
    public final qt2 b;

    public ft2(qt2 qt2Var, byte b) {
        this.a = b;
        this.b = qt2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        qt2 qt2Var = this.b;
        switch (b) {
            case 0:
                suc sucVar = (suc) obj2;
                qt2Var.A0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    j19.v((FrameLayout) qt2Var.b, qt2Var.K0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                qt2Var.q1.setLoading(false);
                if (tL_error2 != null) {
                    j19.v((FrameLayout) qt2Var.b, qt2Var.K0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    qt2Var.J1 = arrayList;
                    if (arrayList.isEmpty()) {
                        ax2.v(null, 2131751828, new d61((FrameLayout) qt2Var.b, qt2Var.K0), 2131624084, 36);
                        return;
                    }
                    qt2Var.v1.d.j3.O(false);
                    qt2Var.m1.E(2);
                    return;
                } else {
                    return;
                }
            case 3:
                suc sucVar2 = (suc) obj2;
                int i2 = qt2.O1;
                qt2Var.A0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                suc sucVar3 = (suc) obj2;
                int i3 = qt2.O1;
                arrayList2.add(htc.G(99, Math.min(cn.M(176.0f) + cn.m, (int) (cn.q.y * 0.25f))));
                arrayList2.add(htc.G(0, cn.M(56.0f)));
                String M0 = xo6.M0(2131751772, null);
                htc htcVar = new htc(39);
                htcVar.d = 101;
                htcVar.m = M0;
                htcVar.A = 0;
                htcVar.N(qt2Var.p1);
                arrayList2.add(htcVar);
                arrayList2.add(htc.D(2, xo6.M0(2131751771, null)));
                yt2 yt2Var = qt2Var.F1;
                if (yt2Var.n && yt2Var.l == 1 && yt2Var.j.size() == 1) {
                    arrayList2.add(htc.u(3, xo6.M0(2131751827, null)));
                    yt2Var.c(arrayList2);
                    arrayList2.add(htc.G(5, cn.M(14.33f)));
                } else {
                    int i4 = yt2Var.l;
                    if (i4 > 0) {
                        int i5 = yt2Var.p;
                        if (i4 == i5) {
                            G = xo6.M0(2131751818, null);
                        } else {
                            G = xo6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = dt2.b;
                        htc M = htc.M(dt2.class);
                        M.d = 100;
                        M.k = 2131231173;
                        M.m = G;
                        M.o = str;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(htc.G(5, cn.M(14.33f)));
                    }
                }
                qra v = pq7.v1(qt2Var.a).v(qt2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(htc.u(21, xo6.M0(2131751801, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(ut2.i((up7) obj3, qt2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(htc.G(22, cn.M(12.0f)));
                    }
                    arrayList2.add(htc.u(23, xo6.M0(2131751798, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(ut2.i((up7) obj4, qt2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(htc.G(24, cn.M(12.0f)));
                    }
                    arrayList2.add(htc.u(25, xo6.M0(2131751799, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(ut2.i((up7) obj5, qt2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(htc.G(26, cn.M(12.0f)));
                    }
                    arrayList2.add(htc.u(27, xo6.M0(2131751796, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(ut2.i((up7) obj6, qt2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                suc sucVar4 = (suc) obj2;
                int i10 = qt2.O1;
                yt2 yt2Var2 = qt2Var.F1;
                arrayList7.add(htc.G(99, (int) (cn.q.y * 0.35f)));
                arrayList7.add(htc.G(0, cn.M(48.0f)));
                if (hh2.w(2, qt2Var.o1)) {
                    arrayList7.add(htc.D(1, cn.H2(cn.R2(xo6.M0(2131751817, null), -1, 0, new ht2(qt2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(htc.D(1, xo6.M0(2131751816, null)));
                }
                arrayList7.add(htc.j(2, qt2Var.E1));
                arrayList7.add(htc.u(3, xo6.G(yt2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                yt2Var2.c(arrayList7);
                return;
        }
    }
}
