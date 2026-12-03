package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class fdc implements Runnable {
    public final byte a;
    public final pdc b;

    public fdc(pdc pdcVar, byte b) {
        this.a = b;
        this.b = pdcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = pdcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        pdcVar.g0[2].L(49);
                        pdcVar.g0[2].P(false, 0.0f);
                        pdcVar.a.d();
                        return;
                    }
                    pdcVar.K0(true);
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = pdcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    pdcVar.n.requestFocus();
                    pl.G3(pdcVar.n);
                    return;
                }
                return;
            case 3:
                ej6 ej6Var = pdcVar.x;
                if (ej6Var != null && ej6Var.getVisibility() == 0) {
                    pdcVar.x.f[0].requestFocus();
                    return;
                }
                return;
            case 4:
                if (pdcVar.h0 != null) {
                    pdcVar.K0(false);
                    return;
                }
                return;
            case 5:
                pdcVar.v0();
                return;
            case 6:
                pl.f3(new fdc(pdcVar, (byte) 7), 150L);
                return;
            default:
                fm2[] fm2VarArr = pdcVar.x.f;
                int length = fm2VarArr.length;
                while (i < length) {
                    fm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            fm2[] fm2VarArr2 = pdcVar.x.f;
            if (i < fm2VarArr2.length) {
                fm2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
