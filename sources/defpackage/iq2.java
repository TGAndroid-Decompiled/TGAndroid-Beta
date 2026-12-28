package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
public final class iq2 implements w7f {
    public final byte a;
    public final tq2 b;

    public iq2(tq2 tq2Var, byte b) {
        this.a = b;
        this.b = tq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        tq2 tq2Var = this.b;
        switch (b) {
            case 0:
                o4f o4fVar = (o4f) obj2;
                tq2Var.A0((ArrayList) obj, true);
                return;
            case 1:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    vs8.v((FrameLayout) tq2Var.b, tq2Var.K0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                tq2Var.q1.setLoading(false);
                if (tL_error2 != null) {
                    vs8.v((FrameLayout) tq2Var.b, tq2Var.K0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    tq2Var.J1 = arrayList;
                    if (arrayList.isEmpty()) {
                        du2.v(null, 2131751828, new u41((FrameLayout) tq2Var.b, tq2Var.K0), 2131624084, 36);
                        return;
                    }
                    tq2Var.v1.d.j3.O(false);
                    tq2Var.m1.E(2);
                    return;
                } else {
                    return;
                }
            case 3:
                o4f o4fVar2 = (o4f) obj2;
                int i2 = tq2.O1;
                tq2Var.A0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                o4f o4fVar3 = (o4f) obj2;
                int i3 = tq2.O1;
                arrayList2.add(d3f.G(99, Math.min(nm.M(176.0f) + nm.m, (int) (nm.q.y * 0.25f))));
                arrayList2.add(d3f.G(0, nm.M(56.0f)));
                String M0 = ki6.M0(2131751772, null);
                d3f d3fVar = new d3f(39);
                d3fVar.d = 101;
                d3fVar.m = M0;
                d3fVar.A = 0;
                d3fVar.N(tq2Var.p1);
                arrayList2.add(d3fVar);
                arrayList2.add(d3f.D(2, ki6.M0(2131751771, null)));
                br2 br2Var = tq2Var.F1;
                if (br2Var.n && br2Var.l == 1 && br2Var.j.size() == 1) {
                    arrayList2.add(d3f.u(3, ki6.M0(2131751827, null)));
                    br2Var.c(arrayList2);
                    arrayList2.add(d3f.G(5, nm.M(14.33f)));
                } else {
                    int i4 = br2Var.l;
                    if (i4 > 0) {
                        int i5 = br2Var.p;
                        if (i4 == i5) {
                            G = ki6.M0(2131751818, null);
                        } else {
                            G = ki6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = gq2.b;
                        d3f M = d3f.M(gq2.class);
                        M.d = 100;
                        M.k = 2131231173;
                        M.m = G;
                        M.o = str;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(d3f.G(5, nm.M(14.33f)));
                    }
                }
                fha v = gj7.w1(tq2Var.a).v(tq2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(d3f.u(21, ki6.M0(2131751801, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(xq2.i((mi7) obj3, tq2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(d3f.G(22, nm.M(12.0f)));
                    }
                    arrayList2.add(d3f.u(23, ki6.M0(2131751798, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(xq2.i((mi7) obj4, tq2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(d3f.G(24, nm.M(12.0f)));
                    }
                    arrayList2.add(d3f.u(25, ki6.M0(2131751799, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(xq2.i((mi7) obj5, tq2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(d3f.G(26, nm.M(12.0f)));
                    }
                    arrayList2.add(d3f.u(27, ki6.M0(2131751796, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(xq2.i((mi7) obj6, tq2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                o4f o4fVar4 = (o4f) obj2;
                int i10 = tq2.O1;
                br2 br2Var2 = tq2Var.F1;
                arrayList7.add(d3f.G(99, (int) (nm.q.y * 0.35f)));
                arrayList7.add(d3f.G(0, nm.M(48.0f)));
                if (pe2.w(2, tq2Var.o1)) {
                    arrayList7.add(d3f.D(1, nm.I2(nm.S2(ki6.M0(2131751817, null), -1, 0, new kq2(tq2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(d3f.D(1, ki6.M0(2131751816, null)));
                }
                arrayList7.add(d3f.j(2, tq2Var.E1));
                arrayList7.add(d3f.u(3, ki6.G(br2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                br2Var2.c(arrayList7);
                return;
        }
    }
}
