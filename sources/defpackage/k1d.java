package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class k1d implements cqc {
    public final byte a;
    public final q1d b;
    public final String[] c;

    public k1d(q1d q1dVar, String[] strArr, byte b) {
        this.a = b;
        this.b = q1dVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        fr3 fr3Var;
        boolean z;
        fr3 fr3Var2;
        t1d t1dVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        q1d q1dVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.D0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                np3 j0 = DictationAsr.j0(str);
                if (j0 == null || DictationAsr.N(j0)) {
                    z2 = false;
                }
                DictationAsr.C0(str);
                DictationAsr.E(j0, str);
                if (z2 && q1dVar.c == 2 && q1dVar.b0 == null && q1dVar.j0 == null) {
                    q1dVar.Q.clear();
                    q1dVar.r();
                }
                String L = cq3.L(str);
                q1dVar.q0 = L;
                h1d h1dVar = q1dVar.O;
                if (h1dVar != null) {
                    h1dVar.setLanguage(L);
                }
                if (q1dVar.c == 2 && (fr3Var = q1dVar.f) != null) {
                    fr3Var.m(str);
                }
                q1dVar.x();
                return;
            default:
                q1dVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.D0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                np3 j02 = DictationAsr.j0(str2);
                if (j02 != null && !DictationAsr.N(j02)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.C0(str2);
                DictationAsr.E(j02, str2);
                if (z && q1dVar.c == 2 && (t1dVar = q1dVar.h) != null) {
                    q1dVar.n = "";
                    if (t1dVar.S1) {
                        t1dVar.A1 = null;
                    }
                    t1dVar.n0 = "";
                    t1dVar.B1 = -1;
                    t1dVar.o0 = null;
                    t1dVar.r0.clear();
                    t1dVar.X0 = true;
                    t1dVar.G0 = 0.0f;
                    t1dVar.F0 = 0.0f;
                    t1dVar.H0 = 0.0f;
                    t1dVar.I0 = 0.0f;
                    t1dVar.K0 = -1.0f;
                    t1dVar.J0 = -1.0f;
                    t1dVar.M0 = -1.0f;
                    t1dVar.O0 = false;
                    t1dVar.V0 = 0L;
                    t1dVar.W0 = 0.0f;
                    t1dVar.D0 = true;
                    t1dVar.c1 = true;
                    t1dVar.invalidate();
                }
                t1d t1dVar2 = q1dVar.h;
                if (t1dVar2 != null) {
                    t1dVar2.setLanguage(cq3.L(str2));
                }
                if (q1dVar.c == 2 && (fr3Var2 = q1dVar.f) != null) {
                    fr3Var2.m(str2);
                }
                q1dVar.x();
                return;
        }
    }
}
