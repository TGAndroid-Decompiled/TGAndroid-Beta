package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class owf implements yjf {
    public final byte a;
    public final vwf b;
    public final String[] c;

    public owf(vwf vwfVar, String[] strArr, byte b) {
        this.a = b;
        this.b = vwfVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        bq3 bq3Var;
        boolean z;
        bq3 bq3Var2;
        ywf ywfVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        vwf vwfVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.D0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                io3 j0 = DictationAsr.j0(str);
                if (j0 == null || DictationAsr.N(j0)) {
                    z2 = false;
                }
                DictationAsr.C0(str);
                DictationAsr.E(j0, str);
                if (z2 && vwfVar.c == 2 && vwfVar.e0 == null && vwfVar.m0 == null) {
                    vwfVar.T.clear();
                    vwfVar.r();
                }
                String M = xo3.M(str);
                vwfVar.t0 = M;
                lwf lwfVar = vwfVar.R;
                if (lwfVar != null) {
                    lwfVar.setLanguage(M);
                }
                if (vwfVar.c == 2 && (bq3Var = vwfVar.f) != null) {
                    bq3Var.m(str);
                }
                vwfVar.x();
                return;
            default:
                vwfVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.D0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                io3 j02 = DictationAsr.j0(str2);
                if (j02 != null && !DictationAsr.N(j02)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.C0(str2);
                DictationAsr.E(j02, str2);
                if (z && vwfVar.c == 2 && (ywfVar = vwfVar.h) != null) {
                    vwfVar.n = "";
                    if (ywfVar.V1) {
                        ywfVar.D1 = null;
                    }
                    ywfVar.q0 = "";
                    ywfVar.E1 = -1;
                    ywfVar.r0 = null;
                    ywfVar.u0.clear();
                    ywfVar.a1 = true;
                    ywfVar.J0 = 0.0f;
                    ywfVar.I0 = 0.0f;
                    ywfVar.K0 = 0.0f;
                    ywfVar.L0 = 0.0f;
                    ywfVar.N0 = -1.0f;
                    ywfVar.M0 = -1.0f;
                    ywfVar.P0 = -1.0f;
                    ywfVar.R0 = false;
                    ywfVar.Y0 = 0L;
                    ywfVar.Z0 = 0.0f;
                    ywfVar.G0 = true;
                    ywfVar.f1 = true;
                    ywfVar.invalidate();
                }
                ywf ywfVar2 = vwfVar.h;
                if (ywfVar2 != null) {
                    ywfVar2.setLanguage(xo3.M(str2));
                }
                if (vwfVar.c == 2 && (bq3Var2 = vwfVar.f) != null) {
                    bq3Var2.m(str2);
                }
                vwfVar.x();
                return;
        }
    }
}
