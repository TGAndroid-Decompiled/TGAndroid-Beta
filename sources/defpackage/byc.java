package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class byc implements zmc {
    public final byte a;
    public final hyc b;
    public final String[] c;

    public byc(hyc hycVar, String[] strArr, byte b) {
        this.a = b;
        this.b = hycVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        cr3 cr3Var;
        boolean z;
        cr3 cr3Var2;
        kyc kycVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        hyc hycVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.s0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                jp3 Z = DictationAsr.Z(str);
                if (Z == null || DictationAsr.D(Z)) {
                    z2 = false;
                }
                DictationAsr.r0(str);
                DictationAsr.v(Z, str);
                if (z2 && hycVar.c == 2 && hycVar.b0 == null && hycVar.j0 == null) {
                    hycVar.Q.clear();
                    hycVar.r();
                }
                String L = zp3.L(str);
                hycVar.q0 = L;
                yxc yxcVar = hycVar.O;
                if (yxcVar != null) {
                    yxcVar.setLanguage(L);
                }
                if (hycVar.c == 2 && (cr3Var = hycVar.f) != null) {
                    cr3Var.m(str);
                }
                hycVar.x();
                return;
            default:
                hycVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.s0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                jp3 Z2 = DictationAsr.Z(str2);
                if (Z2 != null && !DictationAsr.D(Z2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.r0(str2);
                DictationAsr.v(Z2, str2);
                if (z && hycVar.c == 2 && (kycVar = hycVar.h) != null) {
                    hycVar.n = "";
                    if (kycVar.S1) {
                        kycVar.A1 = null;
                    }
                    kycVar.n0 = "";
                    kycVar.B1 = -1;
                    kycVar.o0 = null;
                    kycVar.r0.clear();
                    kycVar.X0 = true;
                    kycVar.G0 = 0.0f;
                    kycVar.F0 = 0.0f;
                    kycVar.H0 = 0.0f;
                    kycVar.I0 = 0.0f;
                    kycVar.K0 = -1.0f;
                    kycVar.J0 = -1.0f;
                    kycVar.M0 = -1.0f;
                    kycVar.O0 = false;
                    kycVar.V0 = 0L;
                    kycVar.W0 = 0.0f;
                    kycVar.D0 = true;
                    kycVar.c1 = true;
                    kycVar.invalidate();
                }
                kyc kycVar2 = hycVar.h;
                if (kycVar2 != null) {
                    kycVar2.setLanguage(zp3.L(str2));
                }
                if (hycVar.c == 2 && (cr3Var2 = hycVar.f) != null) {
                    cr3Var2.m(str2);
                }
                hycVar.x();
                return;
        }
    }
}
