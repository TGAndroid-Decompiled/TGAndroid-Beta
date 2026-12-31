package defpackage;

import java.util.ArrayList;
public final class saf implements rjf {
    public final byte a;
    public final zaf b;

    public saf(zaf zafVar, byte b) {
        this.a = b;
        this.b = zafVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        zaf zafVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                String[] strArr = zafVar.c2;
                arrayList.add(aff.E(null));
                kgfVar.J = true;
                kgfVar.V();
                String str2 = zafVar.Y1;
                if (str2 != null) {
                    M0 = paf.A0(paf.H0(str2, null, null));
                } else {
                    M0 = rf6.M0(2131754983, null);
                }
                arrayList.add(taf.i(3, "", M0, null, null));
                arrayList.add(xaf.i(4, zafVar.U1, zafVar.e2, new kpe(zafVar, kgfVar, (byte) 5), new nq8(zafVar, (byte) 3), null));
                StringBuilder sb = new StringBuilder();
                sb.append(paf.H0(zafVar.Z1, null, null));
                if (zafVar.a2 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = c50.k(new StringBuilder(" ("), strArr[zafVar.a2], ")");
                }
                sb.append(str);
                arrayList.add(taf.i(5, "", paf.A0(sb.toString()), null, new raf(zafVar, (byte) 4)));
                arrayList.add(xaf.i(6, zafVar.W1, false, null, new nq8(zafVar, (byte) 3), null));
                kgfVar.U();
                arrayList.add(aff.E(null));
                kgfVar.V();
                arrayList.add(aff.c(1, 2131232118, rf6.M0(2131743371, null)));
                kgfVar.U();
                return;
            default:
                qpd qpdVar = (qpd) obj;
                jxb jxbVar = (jxb) obj2;
                zafVar.f2 = -1;
                k61 k61Var = zafVar.T1;
                k61Var.setLoading(false);
                if (jxbVar != null) {
                    qp8.v(zafVar.H, zafVar.K0, jxbVar, false);
                    k61Var.setText(rf6.M0(2131747363, null));
                    k61Var.setOnClickListener(new raf(zafVar, (byte) 0));
                    return;
                } else if (qpdVar != null && !qpdVar.result.isEmpty()) {
                    zafVar.W1 = z77.i0(qpdVar.result.get(0), false);
                    zafVar.V1 = false;
                    zafVar.d2.O(true);
                    return;
                } else {
                    k61Var.setText(rf6.M0(2131747363, null));
                    k61Var.setOnClickListener(new raf(zafVar, (byte) 1));
                    return;
                }
        }
    }
}
