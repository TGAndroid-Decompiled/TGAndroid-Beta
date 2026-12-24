package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uq2 implements vpc {
    public final byte a;
    public final gr2 b;

    public uq2(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                jmc jmcVar = (jmc) obj2;
                gr2Var.A0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    vu8.v((FrameLayout) gr2Var.b, gr2Var.H0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                gr2Var.n1.setLoading(false);
                if (tL_error2 != null) {
                    vu8.v((FrameLayout) gr2Var.b, gr2Var.H0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    gr2Var.G1 = arrayList;
                    if (arrayList.isEmpty()) {
                        xu2.u(null, 2131751861, new j41((FrameLayout) gr2Var.b, gr2Var.H0), 2131624070, 36);
                        return;
                    }
                    gr2Var.s1.d.g3.O(false);
                    gr2Var.j1.E(2);
                    return;
                } else {
                    return;
                }
            case 3:
                jmc jmcVar2 = (jmc) obj2;
                int i2 = gr2.L1;
                gr2Var.A0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                jmc jmcVar3 = (jmc) obj2;
                int i3 = gr2.L1;
                arrayList2.add(ykc.G(99, Math.min(bm.M(176.0f) + bm.m, (int) (bm.q.y * 0.25f))));
                arrayList2.add(ykc.G(0, bm.M(56.0f)));
                String M0 = wi6.M0(2131751805, null);
                ykc ykcVar = new ykc(39);
                ykcVar.d = 101;
                ykcVar.m = M0;
                ykcVar.A = 0;
                ykcVar.N(gr2Var.m1);
                arrayList2.add(ykcVar);
                arrayList2.add(ykc.D(2, wi6.M0(2131751804, null)));
                or2 or2Var = gr2Var.C1;
                if (or2Var.n && or2Var.l == 1 && or2Var.j.size() == 1) {
                    arrayList2.add(ykc.u(3, wi6.M0(2131751860, null)));
                    or2Var.c(arrayList2);
                    arrayList2.add(ykc.G(5, bm.M(14.33f)));
                } else {
                    int i4 = or2Var.l;
                    if (i4 > 0) {
                        int i5 = or2Var.p;
                        if (i4 == i5) {
                            G = wi6.M0(2131751851, null);
                        } else {
                            G = wi6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = sq2.b;
                        ykc M = ykc.M(sq2.class);
                        M.d = 100;
                        M.k = 2131231172;
                        M.m = G;
                        M.o = str;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(ykc.G(5, bm.M(14.33f)));
                    }
                }
                yja v = pk7.u1(gr2Var.a).v(gr2Var.k1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(ykc.u(21, wi6.M0(2131751834, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(kr2.i((uj7) obj3, gr2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(ykc.G(22, bm.M(12.0f)));
                    }
                    arrayList2.add(ykc.u(23, wi6.M0(2131751831, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(kr2.i((uj7) obj4, gr2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(ykc.G(24, bm.M(12.0f)));
                    }
                    arrayList2.add(ykc.u(25, wi6.M0(2131751832, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(kr2.i((uj7) obj5, gr2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(ykc.G(26, bm.M(12.0f)));
                    }
                    arrayList2.add(ykc.u(27, wi6.M0(2131751829, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(kr2.i((uj7) obj6, gr2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                jmc jmcVar4 = (jmc) obj2;
                int i10 = gr2.L1;
                or2 or2Var2 = gr2Var.C1;
                arrayList7.add(ykc.G(99, (int) (bm.q.y * 0.35f)));
                arrayList7.add(ykc.G(0, bm.M(48.0f)));
                if (bf2.w(2, gr2Var.l1)) {
                    arrayList7.add(ykc.D(1, bm.H2(bm.R2(wi6.M0(2131751850, null), -1, 0, new wq2(gr2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(ykc.D(1, wi6.M0(2131751849, null)));
                }
                arrayList7.add(ykc.j(2, gr2Var.B1));
                arrayList7.add(ykc.u(3, wi6.G(or2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                or2Var2.c(arrayList7);
                return;
        }
    }
}
