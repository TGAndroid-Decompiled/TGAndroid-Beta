package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class nvc implements mkc {
    public final byte a;
    public final svc b;
    public final String[] c;

    public nvc(svc svcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = svcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        jq3 jq3Var;
        boolean z;
        jq3 jq3Var2;
        vvc vvcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        svc svcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.n0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                so3 V = DictationAsr.V(str);
                if (V == null || DictationAsr.B(V)) {
                    z2 = false;
                }
                DictationAsr.m0(str);
                DictationAsr.u(V, str);
                if (z2 && svcVar.c == 2 && svcVar.Y == null && svcVar.g0 == null) {
                    svcVar.N.clear();
                    svcVar.p();
                }
                String L = ip3.L(str);
                svcVar.n0 = L;
                kvc kvcVar = svcVar.L;
                if (kvcVar != null) {
                    kvcVar.setLanguage(L);
                }
                if (svcVar.c == 2 && (jq3Var = svcVar.f) != null) {
                    jq3Var.l(str);
                }
                svcVar.u();
                return;
            default:
                svcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.n0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                so3 V2 = DictationAsr.V(str2);
                if (V2 != null && !DictationAsr.B(V2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.m0(str2);
                DictationAsr.u(V2, str2);
                if (z && svcVar.c == 2 && (vvcVar = svcVar.h) != null) {
                    svcVar.n = "";
                    if (vvcVar.S1) {
                        vvcVar.A1 = null;
                    }
                    vvcVar.n0 = "";
                    vvcVar.B1 = -1;
                    vvcVar.o0 = null;
                    vvcVar.r0.clear();
                    vvcVar.X0 = true;
                    vvcVar.G0 = 0.0f;
                    vvcVar.F0 = 0.0f;
                    vvcVar.H0 = 0.0f;
                    vvcVar.I0 = 0.0f;
                    vvcVar.K0 = -1.0f;
                    vvcVar.J0 = -1.0f;
                    vvcVar.M0 = -1.0f;
                    vvcVar.O0 = false;
                    vvcVar.V0 = 0L;
                    vvcVar.W0 = 0.0f;
                    vvcVar.D0 = true;
                    vvcVar.c1 = true;
                    vvcVar.invalidate();
                }
                vvc vvcVar2 = svcVar.h;
                if (vvcVar2 != null) {
                    vvcVar2.setLanguage(ip3.L(str2));
                }
                if (svcVar.c == 2 && (jq3Var2 = svcVar.f) != null) {
                    jq3Var2.l(str2);
                }
                svcVar.u();
                return;
        }
    }
}
