package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class hwc implements glc {
    public final byte a;
    public final mwc b;
    public final String[] c;

    public hwc(mwc mwcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = mwcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        mq3 mq3Var;
        boolean z;
        mq3 mq3Var2;
        pwc pwcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        mwc mwcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.n0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                vo3 V = DictationAsr.V(str);
                if (V == null || DictationAsr.B(V)) {
                    z2 = false;
                }
                DictationAsr.m0(str);
                DictationAsr.u(V, str);
                if (z2 && mwcVar.c == 2 && mwcVar.Y == null && mwcVar.g0 == null) {
                    mwcVar.N.clear();
                    mwcVar.p();
                }
                String L = lp3.L(str);
                mwcVar.n0 = L;
                dwc dwcVar = mwcVar.L;
                if (dwcVar != null) {
                    dwcVar.setLanguage(L);
                }
                if (mwcVar.c == 2 && (mq3Var = mwcVar.f) != null) {
                    mq3Var.l(str);
                }
                mwcVar.u();
                return;
            default:
                mwcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.n0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                vo3 V2 = DictationAsr.V(str2);
                if (V2 != null && !DictationAsr.B(V2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.m0(str2);
                DictationAsr.u(V2, str2);
                if (z && mwcVar.c == 2 && (pwcVar = mwcVar.h) != null) {
                    mwcVar.n = "";
                    if (pwcVar.S1) {
                        pwcVar.A1 = null;
                    }
                    pwcVar.n0 = "";
                    pwcVar.B1 = -1;
                    pwcVar.o0 = null;
                    pwcVar.r0.clear();
                    pwcVar.X0 = true;
                    pwcVar.G0 = 0.0f;
                    pwcVar.F0 = 0.0f;
                    pwcVar.H0 = 0.0f;
                    pwcVar.I0 = 0.0f;
                    pwcVar.K0 = -1.0f;
                    pwcVar.J0 = -1.0f;
                    pwcVar.M0 = -1.0f;
                    pwcVar.O0 = false;
                    pwcVar.V0 = 0L;
                    pwcVar.W0 = 0.0f;
                    pwcVar.D0 = true;
                    pwcVar.c1 = true;
                    pwcVar.invalidate();
                }
                pwc pwcVar2 = mwcVar.h;
                if (pwcVar2 != null) {
                    pwcVar2.setLanguage(lp3.L(str2));
                }
                if (mwcVar.c == 2 && (mq3Var2 = mwcVar.f) != null) {
                    mq3Var2.l(str2);
                }
                mwcVar.u();
                return;
        }
    }
}
