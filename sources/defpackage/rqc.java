package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class rqc implements rfc {
    public final byte a;
    public final wqc b;
    public final String[] c;

    public rqc(wqc wqcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = wqcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        jp3 jp3Var;
        boolean z;
        jp3 jp3Var2;
        zqc zqcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        wqc wqcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.c0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                un3 N = DictationAsr.N(str);
                if (N == null || DictationAsr.z(N)) {
                    z2 = false;
                }
                DictationAsr.b0(str);
                DictationAsr.t(N);
                if (z2 && wqcVar.c == 2 && wqcVar.Y == null && wqcVar.g0 == null) {
                    wqcVar.N.clear();
                    wqcVar.q();
                }
                String L = io3.L(str);
                wqcVar.n0 = L;
                oqc oqcVar = wqcVar.L;
                if (oqcVar != null) {
                    oqcVar.setLanguage(L);
                }
                if (wqcVar.c == 2 && (jp3Var = wqcVar.f) != null) {
                    jp3Var.j(str);
                }
                wqcVar.v();
                return;
            default:
                wqcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.c0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                un3 N2 = DictationAsr.N(str2);
                if (N2 != null && !DictationAsr.z(N2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.b0(str2);
                DictationAsr.t(N2);
                if (z && wqcVar.c == 2 && (zqcVar = wqcVar.h) != null) {
                    wqcVar.n = "";
                    if (zqcVar.Q1) {
                        zqcVar.y1 = null;
                    }
                    zqcVar.l0 = "";
                    zqcVar.z1 = -1;
                    zqcVar.m0 = null;
                    zqcVar.p0.clear();
                    zqcVar.V0 = true;
                    zqcVar.E0 = 0.0f;
                    zqcVar.D0 = 0.0f;
                    zqcVar.F0 = 0.0f;
                    zqcVar.G0 = 0.0f;
                    zqcVar.I0 = -1.0f;
                    zqcVar.H0 = -1.0f;
                    zqcVar.K0 = -1.0f;
                    zqcVar.M0 = false;
                    zqcVar.T0 = 0L;
                    zqcVar.U0 = 0.0f;
                    zqcVar.B0 = true;
                    zqcVar.a1 = true;
                    zqcVar.invalidate();
                }
                zqc zqcVar2 = wqcVar.h;
                if (zqcVar2 != null) {
                    zqcVar2.setLanguage(io3.L(str2));
                }
                if (wqcVar.c == 2 && (jp3Var2 = wqcVar.f) != null) {
                    jp3Var2.j(str2);
                }
                wqcVar.v();
                return;
        }
    }
}
