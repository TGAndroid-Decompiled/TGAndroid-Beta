package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class rtc implements qic {
    public final byte a;
    public final wtc b;
    public final String[] c;

    public rtc(wtc wtcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = wtcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        dq3 dq3Var;
        boolean z;
        dq3 dq3Var2;
        ztc ztcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        wtc wtcVar = this.b;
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
                if (z2 && wtcVar.c == 2 && wtcVar.Y == null && wtcVar.g0 == null) {
                    wtcVar.N.clear();
                    wtcVar.p();
                }
                String L = cp3.L(str);
                wtcVar.n0 = L;
                otc otcVar = wtcVar.L;
                if (otcVar != null) {
                    otcVar.setLanguage(L);
                }
                if (wtcVar.c == 2 && (dq3Var = wtcVar.f) != null) {
                    dq3Var.l(str);
                }
                wtcVar.u();
                return;
            default:
                wtcVar.getClass();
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
                if (z && wtcVar.c == 2 && (ztcVar = wtcVar.h) != null) {
                    wtcVar.n = "";
                    if (ztcVar.S1) {
                        ztcVar.A1 = null;
                    }
                    ztcVar.n0 = "";
                    ztcVar.B1 = -1;
                    ztcVar.o0 = null;
                    ztcVar.r0.clear();
                    ztcVar.X0 = true;
                    ztcVar.G0 = 0.0f;
                    ztcVar.F0 = 0.0f;
                    ztcVar.H0 = 0.0f;
                    ztcVar.I0 = 0.0f;
                    ztcVar.K0 = -1.0f;
                    ztcVar.J0 = -1.0f;
                    ztcVar.M0 = -1.0f;
                    ztcVar.O0 = false;
                    ztcVar.V0 = 0L;
                    ztcVar.W0 = 0.0f;
                    ztcVar.D0 = true;
                    ztcVar.c1 = true;
                    ztcVar.invalidate();
                }
                ztc ztcVar2 = wtcVar.h;
                if (ztcVar2 != null) {
                    ztcVar2.setLanguage(cp3.L(str2));
                }
                if (wtcVar.c == 2 && (dq3Var2 = wtcVar.f) != null) {
                    dq3Var2.l(str2);
                }
                wtcVar.u();
                return;
        }
    }
}
