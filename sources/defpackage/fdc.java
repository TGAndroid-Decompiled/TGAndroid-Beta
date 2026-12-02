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
                        pdcVar.g0[2].K(49);
                        pdcVar.g0[2].O(false, 0.0f);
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
                    ol.F3(pdcVar.n);
                    return;
                }
                return;
            case 3:
                dj6 dj6Var = pdcVar.x;
                if (dj6Var != null && dj6Var.getVisibility() == 0) {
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
                ol.e3(new fdc(pdcVar, (byte) 7), 150L);
                return;
            default:
                em2[] em2VarArr = pdcVar.x.f;
                int length = em2VarArr.length;
                while (i < length) {
                    em2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            em2[] em2VarArr2 = pdcVar.x.f;
            if (i < em2VarArr2.length) {
                em2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
