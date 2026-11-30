package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class hqc implements gfc {
    public final byte a;
    public final mqc b;
    public final String[] c;

    public hqc(mqc mqcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = mqcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        mo3 mo3Var;
        boolean z;
        mo3 mo3Var2;
        pqc pqcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        mqc mqcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.c0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                xm3 N = DictationAsr.N(str);
                if (N == null || DictationAsr.z(N)) {
                    z2 = false;
                }
                DictationAsr.b0(str);
                DictationAsr.t(N);
                if (z2 && mqcVar.c == 2 && mqcVar.Y == null && mqcVar.g0 == null) {
                    mqcVar.N.clear();
                    mqcVar.q();
                }
                String L = ln3.L(str);
                mqcVar.n0 = L;
                eqc eqcVar = mqcVar.L;
                if (eqcVar != null) {
                    eqcVar.setLanguage(L);
                }
                if (mqcVar.c == 2 && (mo3Var = mqcVar.f) != null) {
                    mo3Var.j(str);
                }
                mqcVar.v();
                return;
            default:
                mqcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.c0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                xm3 N2 = DictationAsr.N(str2);
                if (N2 != null && !DictationAsr.z(N2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.b0(str2);
                DictationAsr.t(N2);
                if (z && mqcVar.c == 2 && (pqcVar = mqcVar.h) != null) {
                    mqcVar.n = "";
                    if (pqcVar.Q1) {
                        pqcVar.y1 = null;
                    }
                    pqcVar.l0 = "";
                    pqcVar.z1 = -1;
                    pqcVar.m0 = null;
                    pqcVar.p0.clear();
                    pqcVar.V0 = true;
                    pqcVar.E0 = 0.0f;
                    pqcVar.D0 = 0.0f;
                    pqcVar.F0 = 0.0f;
                    pqcVar.G0 = 0.0f;
                    pqcVar.I0 = -1.0f;
                    pqcVar.H0 = -1.0f;
                    pqcVar.K0 = -1.0f;
                    pqcVar.M0 = false;
                    pqcVar.T0 = 0L;
                    pqcVar.U0 = 0.0f;
                    pqcVar.B0 = true;
                    pqcVar.a1 = true;
                    pqcVar.invalidate();
                }
                pqc pqcVar2 = mqcVar.h;
                if (pqcVar2 != null) {
                    pqcVar2.setLanguage(ln3.L(str2));
                }
                if (mqcVar.c == 2 && (mo3Var2 = mqcVar.f) != null) {
                    mo3Var2.j(str2);
                }
                mqcVar.v();
                return;
        }
    }
}
