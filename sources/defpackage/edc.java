package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class edc implements Runnable {
    public final byte a;
    public final odc b;

    public edc(odc odcVar, byte b) {
        this.a = b;
        this.b = odcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        odc odcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = odcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        odcVar.g0[2].L(49);
                        odcVar.g0[2].P(false, 0.0f);
                        odcVar.a.d();
                        return;
                    }
                    odcVar.K0(true);
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = odcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    odcVar.n.requestFocus();
                    ol.F3(odcVar.n);
                    return;
                }
                return;
            case 3:
                cj6 cj6Var = odcVar.x;
                if (cj6Var != null && cj6Var.getVisibility() == 0) {
                    odcVar.x.f[0].requestFocus();
                    return;
                }
                return;
            case 4:
                if (odcVar.h0 != null) {
                    odcVar.K0(false);
                    return;
                }
                return;
            case 5:
                odcVar.v0();
                return;
            case 6:
                ol.e3(new edc(odcVar, (byte) 7), 150L);
                return;
            default:
                em2[] em2VarArr = odcVar.x.f;
                int length = em2VarArr.length;
                while (i < length) {
                    em2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            em2[] em2VarArr2 = odcVar.x.f;
            if (i < em2VarArr2.length) {
                em2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
