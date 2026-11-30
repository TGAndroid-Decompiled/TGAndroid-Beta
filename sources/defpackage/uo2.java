package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uo2 implements zec {
    public final byte a;
    public final gp2 b;

    public uo2(gp2 gp2Var, byte b) {
        this.a = b;
        this.b = gp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        gp2 gp2Var = this.b;
        switch (b) {
            case 0:
                ccc cccVar = (ccc) obj2;
                gp2Var.F0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    km8.u((FrameLayout) gp2Var.b, gp2Var.J0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                gp2Var.r1.setLoading(false);
                if (tL_error2 != null) {
                    km8.u((FrameLayout) gp2Var.b, gp2Var.J0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    gp2Var.K1 = arrayList;
                    if (arrayList.isEmpty()) {
                        ks2.v(null, 2131751862, new e31((FrameLayout) gp2Var.b, gp2Var.J0), 2131624068, 36);
                        return;
                    }
                    gp2Var.w1.d.g3.O(false);
                    gp2Var.n1.F(2);
                    return;
                } else {
                    return;
                }
            case 3:
                ccc cccVar2 = (ccc) obj2;
                int i2 = gp2.P1;
                gp2Var.F0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                ccc cccVar3 = (ccc) obj2;
                int i3 = gp2.P1;
                arrayList2.add(tac.E(99, Math.min(gl.M(176.0f) + gl.m, (int) (gl.q.y * 0.25f))));
                arrayList2.add(tac.E(0, gl.M(56.0f)));
                String M0 = sc6.M0(2131751806, null);
                tac tacVar = new tac(39);
                tacVar.d = 101;
                tacVar.m = M0;
                tacVar.A = 0;
                tacVar.L(gp2Var.q1);
                arrayList2.add(tacVar);
                arrayList2.add(tac.B(2, sc6.M0(2131751805, null)));
                op2 op2Var = gp2Var.G1;
                if (op2Var.n && op2Var.l == 1 && op2Var.j.size() == 1) {
                    arrayList2.add(tac.t(3, sc6.M0(2131751861, null)));
                    op2Var.c(arrayList2);
                    arrayList2.add(tac.E(5, gl.M(14.33f)));
                } else {
                    int i4 = op2Var.l;
                    if (i4 > 0) {
                        int i5 = op2Var.p;
                        if (i4 == i5) {
                            G = sc6.M0(2131751852, null);
                        } else {
                            G = sc6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = so2.b;
                        tac K = tac.K(so2.class);
                        K.d = 100;
                        K.k = 2131231172;
                        K.m = G;
                        K.o = str;
                        K.C = -66560164762966547L;
                        K.r = true;
                        arrayList2.add(K);
                        arrayList2.add(tac.E(5, gl.M(14.33f)));
                    }
                }
                i1d v = ce7.s1(gp2Var.a).v(gp2Var.o1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(tac.t(21, sc6.M0(2131751835, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(kp2.i((hd7) obj3, gp2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(tac.E(22, gl.M(12.0f)));
                    }
                    arrayList2.add(tac.t(23, sc6.M0(2131751832, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(kp2.i((hd7) obj4, gp2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(tac.E(24, gl.M(12.0f)));
                    }
                    arrayList2.add(tac.t(25, sc6.M0(2131751833, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(kp2.i((hd7) obj5, gp2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(tac.E(26, gl.M(12.0f)));
                    }
                    arrayList2.add(tac.t(27, sc6.M0(2131751830, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(kp2.i((hd7) obj6, gp2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                ccc cccVar4 = (ccc) obj2;
                int i10 = gp2.P1;
                op2 op2Var2 = gp2Var.G1;
                arrayList7.add(tac.E(99, (int) (gl.q.y * 0.35f)));
                arrayList7.add(tac.E(0, gl.M(48.0f)));
                if (fd2.w(2, gp2Var.p1)) {
                    arrayList7.add(tac.B(1, gl.E2(gl.O2(sc6.M0(2131751851, null), -1, 0, new wo2(gp2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(tac.B(1, sc6.M0(2131751850, null)));
                }
                arrayList7.add(tac.j(2, gp2Var.F1));
                arrayList7.add(tac.t(3, sc6.G(op2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                op2Var2.c(arrayList7);
                return;
        }
    }
}
