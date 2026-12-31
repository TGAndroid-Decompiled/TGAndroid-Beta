package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
public final class uo2 implements rjf {
    public final byte a;
    public final fp2 b;

    public uo2(fp2 fp2Var, byte b) {
        this.a = b;
        this.b = fp2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        fp2 fp2Var = this.b;
        switch (b) {
            case 0:
                kgf kgfVar = (kgf) obj2;
                fp2Var.z0((ArrayList) obj, true);
                return;
            case 1:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar != null) {
                    qp8.v((FrameLayout) fp2Var.b, fp2Var.K0, jxbVar, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                jxb jxbVar2 = (jxb) obj2;
                fp2Var.q1.setLoading(false);
                if (jxbVar2 != null) {
                    qp8.v((FrameLayout) fp2Var.b, fp2Var.K0, jxbVar2, false);
                    return;
                } else if (arrayList != null) {
                    fp2Var.J1 = arrayList;
                    if (arrayList.isEmpty()) {
                        os2.v(null, 2131751828, new j41((FrameLayout) fp2Var.b, fp2Var.K0), 2131624084, 36);
                        return;
                    }
                    fp2Var.v1.d.j3.O(false);
                    fp2Var.m1.C(2);
                    return;
                } else {
                    return;
                }
            case 3:
                kgf kgfVar2 = (kgf) obj2;
                int i2 = fp2.O1;
                fp2Var.z0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                kgf kgfVar3 = (kgf) obj2;
                int i3 = fp2.O1;
                arrayList2.add(aff.G(99, Math.min(pm.M(176.0f) + pm.m, (int) (pm.q.y * 0.25f))));
                arrayList2.add(aff.G(0, pm.M(56.0f)));
                String M0 = rf6.M0(2131751772, null);
                aff affVar = new aff(39);
                affVar.d = 101;
                affVar.m = M0;
                affVar.A = 0;
                affVar.N(fp2Var.p1);
                arrayList2.add(affVar);
                arrayList2.add(aff.D(2, rf6.M0(2131751771, null)));
                np2 np2Var = fp2Var.F1;
                if (np2Var.n && np2Var.l == 1 && np2Var.j.size() == 1) {
                    arrayList2.add(aff.u(3, rf6.M0(2131751827, null)));
                    np2Var.c(arrayList2);
                    arrayList2.add(aff.G(5, pm.M(14.33f)));
                } else {
                    int i4 = np2Var.l;
                    if (i4 > 0) {
                        int i5 = np2Var.p;
                        if (i4 == i5) {
                            G = rf6.M0(2131751818, null);
                        } else {
                            G = rf6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = so2.b;
                        aff M = aff.M(so2.class);
                        M.d = 100;
                        M.k = 2131231173;
                        M.m = G;
                        M.o = str;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(aff.G(5, pm.M(14.33f)));
                    }
                }
                sca v = gg7.w1(fp2Var.a).v(fp2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(aff.u(21, rf6.M0(2131751801, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(jp2.i((lf7) obj3, fp2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(aff.G(22, pm.M(12.0f)));
                    }
                    arrayList2.add(aff.u(23, rf6.M0(2131751798, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(jp2.i((lf7) obj4, fp2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(aff.G(24, pm.M(12.0f)));
                    }
                    arrayList2.add(aff.u(25, rf6.M0(2131751799, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(jp2.i((lf7) obj5, fp2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(aff.G(26, pm.M(12.0f)));
                    }
                    arrayList2.add(aff.u(27, rf6.M0(2131751796, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(jp2.i((lf7) obj6, fp2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                kgf kgfVar4 = (kgf) obj2;
                int i10 = fp2.O1;
                np2 np2Var2 = fp2Var.F1;
                arrayList7.add(aff.G(99, (int) (pm.q.y * 0.35f)));
                arrayList7.add(aff.G(0, pm.M(48.0f)));
                if (gd2.w(2, fp2Var.o1)) {
                    arrayList7.add(aff.D(1, pm.I2(pm.S2(rf6.M0(2131751817, null), -1, 0, new wo2(fp2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(aff.D(1, rf6.M0(2131751816, null)));
                }
                arrayList7.add(aff.j(2, fp2Var.E1));
                arrayList7.add(aff.u(3, rf6.G(np2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                np2Var2.c(arrayList7);
                return;
        }
    }
}
