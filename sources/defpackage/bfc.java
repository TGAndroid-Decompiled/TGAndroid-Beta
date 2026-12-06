package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class bfc implements Runnable {
    public final byte a;
    public final lfc b;

    public bfc(lfc lfcVar, byte b) {
        this.a = b;
        this.b = lfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = lfcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        lfcVar.g0[2].L(49);
                        lfcVar.g0[2].P(false, 0.0f);
                        lfcVar.a.d();
                        return;
                    }
                    lfcVar.K0(true);
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = lfcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    lfcVar.n.requestFocus();
                    ul.G3(lfcVar.n);
                    return;
                }
                return;
            case 3:
                tj6 tj6Var = lfcVar.x;
                if (tj6Var != null && tj6Var.getVisibility() == 0) {
                    lfcVar.x.f[0].requestFocus();
                    return;
                }
                return;
            case 4:
                if (lfcVar.h0 != null) {
                    lfcVar.K0(false);
                    return;
                }
                return;
            case 5:
                lfcVar.v0();
                return;
            case 6:
                ul.f3(new bfc(lfcVar, (byte) 7), 150L);
                return;
            default:
                jm2[] jm2VarArr = lfcVar.x.f;
                int length = jm2VarArr.length;
                while (i < length) {
                    jm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            jm2[] jm2VarArr2 = lfcVar.x.f;
            if (i < jm2VarArr2.length) {
                jm2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
