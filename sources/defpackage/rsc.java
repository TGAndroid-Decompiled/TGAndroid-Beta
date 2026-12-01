package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class rsc implements phc {
    public final byte a;
    public final wsc b;
    public final String[] c;

    public rsc(wsc wscVar, String[] strArr, byte b) {
        this.a = b;
        this.b = wscVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        ip3 ip3Var;
        boolean z;
        ip3 ip3Var2;
        zsc zscVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        wsc wscVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.d0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                sn3 N = DictationAsr.N(str);
                if (N == null || DictationAsr.z(N)) {
                    z2 = false;
                }
                DictationAsr.c0(str);
                DictationAsr.t(N);
                if (z2 && wscVar.c == 2 && wscVar.Y == null && wscVar.g0 == null) {
                    wscVar.N.clear();
                    wscVar.q();
                }
                String L = ho3.L(str);
                wscVar.n0 = L;
                osc oscVar = wscVar.L;
                if (oscVar != null) {
                    oscVar.setLanguage(L);
                }
                if (wscVar.c == 2 && (ip3Var = wscVar.f) != null) {
                    ip3Var.j(str);
                }
                wscVar.v();
                return;
            default:
                wscVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.d0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                sn3 N2 = DictationAsr.N(str2);
                if (N2 != null && !DictationAsr.z(N2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.c0(str2);
                DictationAsr.t(N2);
                if (z && wscVar.c == 2 && (zscVar = wscVar.h) != null) {
                    wscVar.n = "";
                    if (zscVar.Q1) {
                        zscVar.y1 = null;
                    }
                    zscVar.l0 = "";
                    zscVar.z1 = -1;
                    zscVar.m0 = null;
                    zscVar.p0.clear();
                    zscVar.V0 = true;
                    zscVar.E0 = 0.0f;
                    zscVar.D0 = 0.0f;
                    zscVar.F0 = 0.0f;
                    zscVar.G0 = 0.0f;
                    zscVar.I0 = -1.0f;
                    zscVar.H0 = -1.0f;
                    zscVar.K0 = -1.0f;
                    zscVar.M0 = false;
                    zscVar.T0 = 0L;
                    zscVar.U0 = 0.0f;
                    zscVar.B0 = true;
                    zscVar.a1 = true;
                    zscVar.invalidate();
                }
                zsc zscVar2 = wscVar.h;
                if (zscVar2 != null) {
                    zscVar2.setLanguage(ho3.L(str2));
                }
                if (wscVar.c == 2 && (ip3Var2 = wscVar.f) != null) {
                    ip3Var2.j(str2);
                }
                wscVar.v();
                return;
        }
    }
}
