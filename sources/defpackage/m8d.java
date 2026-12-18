package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class m8d implements yvc {
    public final byte a;
    public final s8d b;
    public final String[] c;

    public m8d(s8d s8dVar, String[] strArr, byte b) {
        this.a = b;
        this.b = s8dVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        qt3 qt3Var;
        boolean z;
        qt3 qt3Var2;
        v8d v8dVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        s8d s8dVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.s0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                yr3 Z = DictationAsr.Z(str);
                if (Z == null || DictationAsr.D(Z)) {
                    z2 = false;
                }
                DictationAsr.r0(str);
                DictationAsr.v(Z, str);
                if (z2 && s8dVar.c == 2 && s8dVar.e0 == null && s8dVar.m0 == null) {
                    s8dVar.T.clear();
                    s8dVar.r();
                }
                String L = ns3.L(str);
                s8dVar.t0 = L;
                j8d j8dVar = s8dVar.R;
                if (j8dVar != null) {
                    j8dVar.setLanguage(L);
                }
                if (s8dVar.c == 2 && (qt3Var = s8dVar.f) != null) {
                    qt3Var.m(str);
                }
                s8dVar.x();
                return;
            default:
                s8dVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.s0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                yr3 Z2 = DictationAsr.Z(str2);
                if (Z2 != null && !DictationAsr.D(Z2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.r0(str2);
                DictationAsr.v(Z2, str2);
                if (z && s8dVar.c == 2 && (v8dVar = s8dVar.h) != null) {
                    s8dVar.n = "";
                    if (v8dVar.V1) {
                        v8dVar.D1 = null;
                    }
                    v8dVar.q0 = "";
                    v8dVar.E1 = -1;
                    v8dVar.r0 = null;
                    v8dVar.u0.clear();
                    v8dVar.a1 = true;
                    v8dVar.J0 = 0.0f;
                    v8dVar.I0 = 0.0f;
                    v8dVar.K0 = 0.0f;
                    v8dVar.L0 = 0.0f;
                    v8dVar.N0 = -1.0f;
                    v8dVar.M0 = -1.0f;
                    v8dVar.P0 = -1.0f;
                    v8dVar.R0 = false;
                    v8dVar.Y0 = 0L;
                    v8dVar.Z0 = 0.0f;
                    v8dVar.G0 = true;
                    v8dVar.f1 = true;
                    v8dVar.invalidate();
                }
                v8d v8dVar2 = s8dVar.h;
                if (v8dVar2 != null) {
                    v8dVar2.setLanguage(ns3.L(str2));
                }
                if (s8dVar.c == 2 && (qt3Var2 = s8dVar.f) != null) {
                    qt3Var2.m(str2);
                }
                s8dVar.x();
                return;
        }
    }
}
