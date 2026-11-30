package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class rrc implements ngc {
    public final byte a;
    public final wrc b;
    public final String[] c;

    public rrc(wrc wrcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = wrcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        po3 po3Var;
        boolean z;
        po3 po3Var2;
        zrc zrcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        wrc wrcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.d0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                an3 N = DictationAsr.N(str);
                if (N == null || DictationAsr.z(N)) {
                    z2 = false;
                }
                DictationAsr.c0(str);
                DictationAsr.t(N);
                if (z2 && wrcVar.c == 2 && wrcVar.Y == null && wrcVar.g0 == null) {
                    wrcVar.N.clear();
                    wrcVar.q();
                }
                String L = on3.L(str);
                wrcVar.n0 = L;
                orc orcVar = wrcVar.L;
                if (orcVar != null) {
                    orcVar.setLanguage(L);
                }
                if (wrcVar.c == 2 && (po3Var = wrcVar.f) != null) {
                    po3Var.j(str);
                }
                wrcVar.v();
                return;
            default:
                wrcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.d0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                an3 N2 = DictationAsr.N(str2);
                if (N2 != null && !DictationAsr.z(N2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.c0(str2);
                DictationAsr.t(N2);
                if (z && wrcVar.c == 2 && (zrcVar = wrcVar.h) != null) {
                    wrcVar.n = "";
                    if (zrcVar.Q1) {
                        zrcVar.y1 = null;
                    }
                    zrcVar.l0 = "";
                    zrcVar.z1 = -1;
                    zrcVar.m0 = null;
                    zrcVar.p0.clear();
                    zrcVar.V0 = true;
                    zrcVar.E0 = 0.0f;
                    zrcVar.D0 = 0.0f;
                    zrcVar.F0 = 0.0f;
                    zrcVar.G0 = 0.0f;
                    zrcVar.I0 = -1.0f;
                    zrcVar.H0 = -1.0f;
                    zrcVar.K0 = -1.0f;
                    zrcVar.M0 = false;
                    zrcVar.T0 = 0L;
                    zrcVar.U0 = 0.0f;
                    zrcVar.B0 = true;
                    zrcVar.a1 = true;
                    zrcVar.invalidate();
                }
                zrc zrcVar2 = wrcVar.h;
                if (zrcVar2 != null) {
                    zrcVar2.setLanguage(on3.L(str2));
                }
                if (wrcVar.c == 2 && (po3Var2 = wrcVar.f) != null) {
                    po3Var2.j(str2);
                }
                wrcVar.v();
                return;
        }
    }
}
