package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class rxc implements qmc {
    public final byte a;
    public final wxc b;
    public final String[] c;

    public rxc(wxc wxcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = wxcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        zq3 zq3Var;
        boolean z;
        zq3 zq3Var2;
        zxc zxcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        wxc wxcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.p0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                hp3 W = DictationAsr.W(str);
                if (W == null || DictationAsr.B(W)) {
                    z2 = false;
                }
                DictationAsr.o0(str);
                DictationAsr.u(W, str);
                if (z2 && wxcVar.c == 2 && wxcVar.Y == null && wxcVar.g0 == null) {
                    wxcVar.N.clear();
                    wxcVar.p();
                }
                String L = xp3.L(str);
                wxcVar.n0 = L;
                nxc nxcVar = wxcVar.L;
                if (nxcVar != null) {
                    nxcVar.setLanguage(L);
                }
                if (wxcVar.c == 2 && (zq3Var = wxcVar.f) != null) {
                    zq3Var.m(str);
                }
                wxcVar.v();
                return;
            default:
                wxcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.p0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                hp3 W2 = DictationAsr.W(str2);
                if (W2 != null && !DictationAsr.B(W2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.o0(str2);
                DictationAsr.u(W2, str2);
                if (z && wxcVar.c == 2 && (zxcVar = wxcVar.h) != null) {
                    wxcVar.n = "";
                    if (zxcVar.S1) {
                        zxcVar.A1 = null;
                    }
                    zxcVar.n0 = "";
                    zxcVar.B1 = -1;
                    zxcVar.o0 = null;
                    zxcVar.r0.clear();
                    zxcVar.X0 = true;
                    zxcVar.G0 = 0.0f;
                    zxcVar.F0 = 0.0f;
                    zxcVar.H0 = 0.0f;
                    zxcVar.I0 = 0.0f;
                    zxcVar.K0 = -1.0f;
                    zxcVar.J0 = -1.0f;
                    zxcVar.M0 = -1.0f;
                    zxcVar.O0 = false;
                    zxcVar.V0 = 0L;
                    zxcVar.W0 = 0.0f;
                    zxcVar.D0 = true;
                    zxcVar.c1 = true;
                    zxcVar.invalidate();
                }
                zxc zxcVar2 = wxcVar.h;
                if (zxcVar2 != null) {
                    zxcVar2.setLanguage(xp3.L(str2));
                }
                if (wxcVar.c == 2 && (zq3Var2 = wxcVar.f) != null) {
                    zq3Var2.m(str2);
                }
                wxcVar.v();
                return;
        }
    }
}
