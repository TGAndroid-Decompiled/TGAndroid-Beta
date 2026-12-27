package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class eue implements qhe {
    public final byte a;
    public final lue b;
    public final String[] c;

    public eue(lue lueVar, String[] strArr, byte b) {
        this.a = b;
        this.b = lueVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        ru3 ru3Var;
        boolean z;
        ru3 ru3Var2;
        oue oueVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        lue lueVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.D0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                ys3 j0 = DictationAsr.j0(str);
                if (j0 == null || DictationAsr.N(j0)) {
                    z2 = false;
                }
                DictationAsr.C0(str);
                DictationAsr.E(j0, str);
                if (z2 && lueVar.c == 2 && lueVar.e0 == null && lueVar.m0 == null) {
                    lueVar.T.clear();
                    lueVar.r();
                }
                String L = nt3.L(str);
                lueVar.t0 = L;
                bue bueVar = lueVar.R;
                if (bueVar != null) {
                    bueVar.setLanguage(L);
                }
                if (lueVar.c == 2 && (ru3Var = lueVar.f) != null) {
                    ru3Var.m(str);
                }
                lueVar.x();
                return;
            default:
                lueVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.D0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                ys3 j02 = DictationAsr.j0(str2);
                if (j02 != null && !DictationAsr.N(j02)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.C0(str2);
                DictationAsr.E(j02, str2);
                if (z && lueVar.c == 2 && (oueVar = lueVar.h) != null) {
                    lueVar.n = "";
                    if (oueVar.V1) {
                        oueVar.D1 = null;
                    }
                    oueVar.q0 = "";
                    oueVar.E1 = -1;
                    oueVar.r0 = null;
                    oueVar.u0.clear();
                    oueVar.a1 = true;
                    oueVar.J0 = 0.0f;
                    oueVar.I0 = 0.0f;
                    oueVar.K0 = 0.0f;
                    oueVar.L0 = 0.0f;
                    oueVar.N0 = -1.0f;
                    oueVar.M0 = -1.0f;
                    oueVar.P0 = -1.0f;
                    oueVar.R0 = false;
                    oueVar.Y0 = 0L;
                    oueVar.Z0 = 0.0f;
                    oueVar.G0 = true;
                    oueVar.f1 = true;
                    oueVar.invalidate();
                }
                oue oueVar2 = lueVar.h;
                if (oueVar2 != null) {
                    oueVar2.setLanguage(nt3.L(str2));
                }
                if (lueVar.c == 2 && (ru3Var2 = lueVar.f) != null) {
                    ru3Var2.m(str2);
                }
                lueVar.x();
                return;
        }
    }
}
