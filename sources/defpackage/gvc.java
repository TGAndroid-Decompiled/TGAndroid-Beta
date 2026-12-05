package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class gvc implements fkc {
    public final byte a;
    public final lvc b;
    public final String[] c;

    public gvc(lvc lvcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = lvcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        eq3 eq3Var;
        boolean z;
        eq3 eq3Var2;
        ovc ovcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        lvc lvcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.n0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                mo3 V = DictationAsr.V(str);
                if (V == null || DictationAsr.B(V)) {
                    z2 = false;
                }
                DictationAsr.m0(str);
                DictationAsr.u(V, str);
                if (z2 && lvcVar.c == 2 && lvcVar.Y == null && lvcVar.g0 == null) {
                    lvcVar.N.clear();
                    lvcVar.p();
                }
                String L = dp3.L(str);
                lvcVar.n0 = L;
                dvc dvcVar = lvcVar.L;
                if (dvcVar != null) {
                    dvcVar.setLanguage(L);
                }
                if (lvcVar.c == 2 && (eq3Var = lvcVar.f) != null) {
                    eq3Var.l(str);
                }
                lvcVar.u();
                return;
            default:
                lvcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.n0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                mo3 V2 = DictationAsr.V(str2);
                if (V2 != null && !DictationAsr.B(V2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.m0(str2);
                DictationAsr.u(V2, str2);
                if (z && lvcVar.c == 2 && (ovcVar = lvcVar.h) != null) {
                    lvcVar.n = "";
                    if (ovcVar.S1) {
                        ovcVar.A1 = null;
                    }
                    ovcVar.n0 = "";
                    ovcVar.B1 = -1;
                    ovcVar.o0 = null;
                    ovcVar.r0.clear();
                    ovcVar.X0 = true;
                    ovcVar.G0 = 0.0f;
                    ovcVar.F0 = 0.0f;
                    ovcVar.H0 = 0.0f;
                    ovcVar.I0 = 0.0f;
                    ovcVar.K0 = -1.0f;
                    ovcVar.J0 = -1.0f;
                    ovcVar.M0 = -1.0f;
                    ovcVar.O0 = false;
                    ovcVar.V0 = 0L;
                    ovcVar.W0 = 0.0f;
                    ovcVar.D0 = true;
                    ovcVar.c1 = true;
                    ovcVar.invalidate();
                }
                ovc ovcVar2 = lvcVar.h;
                if (ovcVar2 != null) {
                    ovcVar2.setLanguage(dp3.L(str2));
                }
                if (lvcVar.c == 2 && (eq3Var2 = lvcVar.f) != null) {
                    eq3Var2.l(str2);
                }
                lvcVar.u();
                return;
        }
    }
}
