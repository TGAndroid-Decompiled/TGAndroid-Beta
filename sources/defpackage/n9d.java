package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class n9d implements cxc {
    public final byte a;
    public final u9d b;
    public final String[] c;

    public n9d(u9d u9dVar, String[] strArr, byte b) {
        this.a = b;
        this.b = u9dVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        vu3 vu3Var;
        boolean z;
        vu3 vu3Var2;
        x9d x9dVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        u9d u9dVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.D0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                dt3 j0 = DictationAsr.j0(str);
                if (j0 == null || DictationAsr.N(j0)) {
                    z2 = false;
                }
                DictationAsr.C0(str);
                DictationAsr.E(j0, str);
                if (z2 && u9dVar.c == 2 && u9dVar.e0 == null && u9dVar.m0 == null) {
                    u9dVar.T.clear();
                    u9dVar.r();
                }
                String L = st3.L(str);
                u9dVar.t0 = L;
                j9d j9dVar = u9dVar.R;
                if (j9dVar != null) {
                    j9dVar.setLanguage(L);
                }
                if (u9dVar.c == 2 && (vu3Var = u9dVar.f) != null) {
                    vu3Var.m(str);
                }
                u9dVar.x();
                return;
            default:
                u9dVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.D0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                dt3 j02 = DictationAsr.j0(str2);
                if (j02 != null && !DictationAsr.N(j02)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.C0(str2);
                DictationAsr.E(j02, str2);
                if (z && u9dVar.c == 2 && (x9dVar = u9dVar.h) != null) {
                    u9dVar.n = "";
                    if (x9dVar.V1) {
                        x9dVar.D1 = null;
                    }
                    x9dVar.q0 = "";
                    x9dVar.E1 = -1;
                    x9dVar.r0 = null;
                    x9dVar.u0.clear();
                    x9dVar.a1 = true;
                    x9dVar.J0 = 0.0f;
                    x9dVar.I0 = 0.0f;
                    x9dVar.K0 = 0.0f;
                    x9dVar.L0 = 0.0f;
                    x9dVar.N0 = -1.0f;
                    x9dVar.M0 = -1.0f;
                    x9dVar.P0 = -1.0f;
                    x9dVar.R0 = false;
                    x9dVar.Y0 = 0L;
                    x9dVar.Z0 = 0.0f;
                    x9dVar.G0 = true;
                    x9dVar.f1 = true;
                    x9dVar.invalidate();
                }
                x9d x9dVar2 = u9dVar.h;
                if (x9dVar2 != null) {
                    x9dVar2.setLanguage(st3.L(str2));
                }
                if (u9dVar.c == 2 && (vu3Var2 = u9dVar.f) != null) {
                    vu3Var2.m(str2);
                }
                u9dVar.x();
                return;
        }
    }
}
