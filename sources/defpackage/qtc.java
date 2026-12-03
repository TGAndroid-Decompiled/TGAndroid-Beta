package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class qtc implements pic {
    public final byte a;
    public final vtc b;
    public final String[] c;

    public qtc(vtc vtcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = vtcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        dq3 dq3Var;
        boolean z;
        dq3 dq3Var2;
        ytc ytcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        vtc vtcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.i0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                lo3 R = DictationAsr.R(str);
                if (R == null || DictationAsr.z(R)) {
                    z2 = false;
                }
                DictationAsr.h0(str);
                DictationAsr.t(R, str);
                if (z2 && vtcVar.c == 2 && vtcVar.Y == null && vtcVar.g0 == null) {
                    vtcVar.N.clear();
                    vtcVar.p();
                }
                String L = cp3.L(str);
                vtcVar.n0 = L;
                ntc ntcVar = vtcVar.L;
                if (ntcVar != null) {
                    ntcVar.setLanguage(L);
                }
                if (vtcVar.c == 2 && (dq3Var = vtcVar.f) != null) {
                    dq3Var.l(str);
                }
                vtcVar.u();
                return;
            default:
                vtcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.i0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                lo3 R2 = DictationAsr.R(str2);
                if (R2 != null && !DictationAsr.z(R2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.h0(str2);
                DictationAsr.t(R2, str2);
                if (z && vtcVar.c == 2 && (ytcVar = vtcVar.h) != null) {
                    vtcVar.n = "";
                    if (ytcVar.S1) {
                        ytcVar.A1 = null;
                    }
                    ytcVar.n0 = "";
                    ytcVar.B1 = -1;
                    ytcVar.o0 = null;
                    ytcVar.r0.clear();
                    ytcVar.X0 = true;
                    ytcVar.G0 = 0.0f;
                    ytcVar.F0 = 0.0f;
                    ytcVar.H0 = 0.0f;
                    ytcVar.I0 = 0.0f;
                    ytcVar.K0 = -1.0f;
                    ytcVar.J0 = -1.0f;
                    ytcVar.M0 = -1.0f;
                    ytcVar.O0 = false;
                    ytcVar.V0 = 0L;
                    ytcVar.W0 = 0.0f;
                    ytcVar.D0 = true;
                    ytcVar.c1 = true;
                    ytcVar.invalidate();
                }
                ytc ytcVar2 = vtcVar.h;
                if (ytcVar2 != null) {
                    ytcVar2.setLanguage(cp3.L(str2));
                }
                if (vtcVar.c == 2 && (dq3Var2 = vtcVar.f) != null) {
                    dq3Var2.l(str2);
                }
                vtcVar.u();
                return;
        }
    }
}
