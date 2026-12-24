package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class lsc implements Runnable {
    public final byte a;
    public final usc b;

    public lsc(usc uscVar, byte b) {
        this.a = b;
        this.b = uscVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        usc uscVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = uscVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        uscVar.f0[2].L(49);
                        uscVar.f0[2].P(false, 0.0f);
                        uscVar.a.d();
                        return;
                    }
                    uscVar.N0(true);
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = uscVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    uscVar.n.requestFocus();
                    cn.I3(uscVar.n);
                    return;
                }
                return;
            case 2:
                ms6 ms6Var = uscVar.s;
                if (ms6Var != null && ms6Var.getVisibility() == 0) {
                    uscVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 3:
                if (uscVar.g0 != null) {
                    uscVar.N0(false);
                    return;
                }
                return;
            case 4:
                uscVar.x0();
                return;
            case 5:
                cn.h3(new lsc(uscVar, (byte) 7), 150L);
                return;
            case 6:
                uscVar.Q0();
                return;
            case 7:
                ep2[] ep2VarArr = uscVar.s.f;
                int length = ep2VarArr.length;
                while (i < length) {
                    ep2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            ep2[] ep2VarArr2 = uscVar.s.f;
            if (i < ep2VarArr2.length) {
                ep2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
