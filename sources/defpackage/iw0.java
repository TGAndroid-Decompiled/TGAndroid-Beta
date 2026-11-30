package defpackage;

import java.util.Arrays;
import java.util.Iterator;
public final class iw0 implements dt3 {
    public final byte a;
    public final Object b;

    public iw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(pta ptaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pn) obj).e();
                return;
            case 1:
                w21 w21Var = (w21) obj;
                if (w21Var.d == ptaVar) {
                    w21Var.d = null;
                    return;
                }
                return;
            case 2:
                l11 l11Var = (l11) obj;
                if (!z) {
                    l11Var.run();
                    return;
                }
                return;
            case 3:
                na1 na1Var = (na1) obj;
                pta ptaVar2 = na1Var.F;
                if (ptaVar2 != null) {
                    ptaVar2.d();
                    na1Var.F = null;
                    return;
                }
                return;
            case 4:
                m42 m42Var = (m42) obj;
                m42Var.m0 = null;
                m42Var.n0 = 1.0f;
                m42Var.m0();
                return;
            case 5:
                cp7 cp7Var = (cp7) obj;
                if (cp7Var.e) {
                    f = cp7Var.b;
                }
                cp7Var.a = f;
                cp7Var.e = false;
                ep7 ep7Var = cp7Var.f;
                bp7[] bp7VarArr = ep7Var.b;
                cp7 cp7Var2 = ep7Var.U;
                if (!ep7Var.h) {
                    ep7Var.K0();
                    if (!cp7Var2.b()) {
                        Iterator it = ep7Var.V.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            cp7 cp7Var3 = (cp7) it.next();
                            if (cp7Var3.b()) {
                                z2 = true;
                            } else if (cp7Var3.b == cp7Var2.b) {
                                it.remove();
                            }
                        }
                        for (cp7 cp7Var4 : ep7Var.W.values()) {
                            z2 |= cp7Var4.b();
                        }
                        if (!z2) {
                            Arrays.fill(ep7Var.X, (Object) null);
                            for (bp7 bp7Var : bp7VarArr) {
                                ap7 ap7Var = bp7Var.f;
                                if (tn8.A(ap7Var)) {
                                    int i = ap7.w3;
                                    ap7Var.O1();
                                }
                            }
                            for (int i2 = 0; i2 < bp7VarArr.length; i2++) {
                                ep7Var.O0(i2);
                                ep7Var.M0(i2);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                d68 d68Var = (d68) obj;
                if (ptaVar == d68Var.c) {
                    d68Var.c = null;
                    return;
                }
                return;
            case 7:
                ((bg8) obj).E();
                return;
            case 8:
                uba ubaVar = (uba) obj;
                ubaVar.q = false;
                ubaVar.dismiss();
                return;
            case 9:
                vba vbaVar = (vba) obj;
                vbaVar.s = false;
                vbaVar.r = false;
                if (!z) {
                    ptaVar.d();
                }
                if (ptaVar == vbaVar.f) {
                    vbaVar.f = null;
                    return;
                }
                return;
            case 10:
                dia diaVar = (dia) obj;
                diaVar.z1.setVisibility(8);
                diaVar.u2.setVisibility(8);
                bia biaVar = diaVar.G1;
                biaVar.f = null;
                biaVar.f();
                diaVar.w2 = null;
                diaVar.H2 = false;
                return;
            case 11:
                dia diaVar2 = ((lha) obj).d;
                diaVar2.A1.setVisibility(8);
                diaVar2.B1.setVisibility(8);
                diaVar2.t2.setVisibility(8);
                diaVar2.w2 = null;
                return;
            case 12:
                ((gia) obj).c.setTag(2131296665, null);
                return;
            case 13:
                ((ewc) obj).f(z, f);
                return;
            default:
                kyc kycVar = (kyc) obj;
                kycVar.b0 = null;
                kycVar.c0 = 1.0f;
                kycVar.F0();
                return;
        }
    }
}
