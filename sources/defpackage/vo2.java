package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vo2 implements ggc {
    public final byte a;
    public final hp2 b;

    public vo2(hp2 hp2Var, byte b) {
        this.a = b;
        this.b = hp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        hp2 hp2Var = this.b;
        switch (b) {
            case 0:
                jdc jdcVar = (jdc) obj2;
                hp2Var.F0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    tn8.u((FrameLayout) hp2Var.b, hp2Var.J0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                hp2Var.r1.setLoading(false);
                if (tL_error2 != null) {
                    tn8.u((FrameLayout) hp2Var.b, hp2Var.J0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    hp2Var.K1 = arrayList;
                    if (arrayList.isEmpty()) {
                        ls2.u(null, 2131751862, new e31((FrameLayout) hp2Var.b, hp2Var.J0), 2131624068, 36);
                        return;
                    }
                    hp2Var.w1.d.g3.O(false);
                    hp2Var.n1.F(2);
                    return;
                } else {
                    return;
                }
            case 3:
                jdc jdcVar2 = (jdc) obj2;
                int i2 = hp2.P1;
                hp2Var.F0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                jdc jdcVar3 = (jdc) obj2;
                int i3 = hp2.P1;
                arrayList2.add(acc.E(99, Math.min(hl.M(176.0f) + hl.m, (int) (hl.q.y * 0.25f))));
                arrayList2.add(acc.E(0, hl.M(56.0f)));
                String M0 = xd6.M0(2131751806, null);
                acc accVar = new acc(39);
                accVar.d = 101;
                accVar.m = M0;
                accVar.A = 0;
                accVar.L(hp2Var.q1);
                arrayList2.add(accVar);
                arrayList2.add(acc.B(2, xd6.M0(2131751805, null)));
                pp2 pp2Var = hp2Var.G1;
                if (pp2Var.n && pp2Var.l == 1 && pp2Var.j.size() == 1) {
                    arrayList2.add(acc.t(3, xd6.M0(2131751861, null)));
                    pp2Var.c(arrayList2);
                    arrayList2.add(acc.E(5, hl.M(14.33f)));
                } else {
                    int i4 = pp2Var.l;
                    if (i4 > 0) {
                        int i5 = pp2Var.p;
                        if (i4 == i5) {
                            G = xd6.M0(2131751852, null);
                        } else {
                            G = xd6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = to2.b;
                        acc K = acc.K(to2.class);
                        K.d = 100;
                        K.k = 2131231172;
                        K.m = G;
                        K.o = str;
                        K.C = -66560164762966547L;
                        K.r = true;
                        arrayList2.add(K);
                        arrayList2.add(acc.E(5, hl.M(14.33f)));
                    }
                }
                a3d v = ef7.s1(hp2Var.a).v(hp2Var.o1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(acc.t(21, xd6.M0(2131751835, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(lp2.i((je7) obj3, hp2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(acc.E(22, hl.M(12.0f)));
                    }
                    arrayList2.add(acc.t(23, xd6.M0(2131751832, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(lp2.i((je7) obj4, hp2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(acc.E(24, hl.M(12.0f)));
                    }
                    arrayList2.add(acc.t(25, xd6.M0(2131751833, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(lp2.i((je7) obj5, hp2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(acc.E(26, hl.M(12.0f)));
                    }
                    arrayList2.add(acc.t(27, xd6.M0(2131751830, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(lp2.i((je7) obj6, hp2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                jdc jdcVar4 = (jdc) obj2;
                int i10 = hp2.P1;
                pp2 pp2Var2 = hp2Var.G1;
                arrayList7.add(acc.E(99, (int) (hl.q.y * 0.35f)));
                arrayList7.add(acc.E(0, hl.M(48.0f)));
                if (gd2.w(2, hp2Var.p1)) {
                    arrayList7.add(acc.B(1, hl.E2(hl.O2(xd6.M0(2131751851, null), -1, 0, new xo2(hp2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(acc.B(1, xd6.M0(2131751850, null)));
                }
                arrayList7.add(acc.j(2, hp2Var.F1));
                arrayList7.add(acc.t(3, xd6.G(pp2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                pp2Var2.c(arrayList7);
                return;
        }
    }
}
