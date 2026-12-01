package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class usc implements shc {
    public final byte a;
    public final zsc b;
    public final String[] c;

    public usc(zsc zscVar, String[] strArr, byte b) {
        this.a = b;
        this.b = zscVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        jp3 jp3Var;
        boolean z;
        jp3 jp3Var2;
        ctc ctcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        zsc zscVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.d0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                tn3 N = DictationAsr.N(str);
                if (N == null || DictationAsr.z(N)) {
                    z2 = false;
                }
                DictationAsr.c0(str);
                DictationAsr.t(N);
                if (z2 && zscVar.c == 2 && zscVar.Y == null && zscVar.g0 == null) {
                    zscVar.N.clear();
                    zscVar.q();
                }
                String L = io3.L(str);
                zscVar.n0 = L;
                rsc rscVar = zscVar.L;
                if (rscVar != null) {
                    rscVar.setLanguage(L);
                }
                if (zscVar.c == 2 && (jp3Var = zscVar.f) != null) {
                    jp3Var.j(str);
                }
                zscVar.v();
                return;
            default:
                zscVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.d0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                tn3 N2 = DictationAsr.N(str2);
                if (N2 != null && !DictationAsr.z(N2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.c0(str2);
                DictationAsr.t(N2);
                if (z && zscVar.c == 2 && (ctcVar = zscVar.h) != null) {
                    zscVar.n = "";
                    if (ctcVar.Q1) {
                        ctcVar.y1 = null;
                    }
                    ctcVar.l0 = "";
                    ctcVar.z1 = -1;
                    ctcVar.m0 = null;
                    ctcVar.p0.clear();
                    ctcVar.V0 = true;
                    ctcVar.E0 = 0.0f;
                    ctcVar.D0 = 0.0f;
                    ctcVar.F0 = 0.0f;
                    ctcVar.G0 = 0.0f;
                    ctcVar.I0 = -1.0f;
                    ctcVar.H0 = -1.0f;
                    ctcVar.K0 = -1.0f;
                    ctcVar.M0 = false;
                    ctcVar.T0 = 0L;
                    ctcVar.U0 = 0.0f;
                    ctcVar.B0 = true;
                    ctcVar.a1 = true;
                    ctcVar.invalidate();
                }
                ctc ctcVar2 = zscVar.h;
                if (ctcVar2 != null) {
                    ctcVar2.setLanguage(io3.L(str2));
                }
                if (zscVar.c == 2 && (jp3Var2 = zscVar.f) != null) {
                    jp3Var2.j(str2);
                }
                zscVar.v();
                return;
        }
    }
}
