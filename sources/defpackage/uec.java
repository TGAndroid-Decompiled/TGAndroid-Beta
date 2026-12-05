package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class uec implements Runnable {
    public final byte a;
    public final efc b;

    public uec(efc efcVar, byte b) {
        this.a = b;
        this.b = efcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = efcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        efcVar.g0[2].L(49);
                        efcVar.g0[2].P(false, 0.0f);
                        efcVar.a.d();
                        return;
                    }
                    efcVar.K0(true);
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = efcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    efcVar.n.requestFocus();
                    pl.G3(efcVar.n);
                    return;
                }
                return;
            case 3:
                oj6 oj6Var = efcVar.x;
                if (oj6Var != null && oj6Var.getVisibility() == 0) {
                    efcVar.x.f[0].requestFocus();
                    return;
                }
                return;
            case 4:
                if (efcVar.h0 != null) {
                    efcVar.K0(false);
                    return;
                }
                return;
            case 5:
                efcVar.v0();
                return;
            case 6:
                pl.f3(new uec(efcVar, (byte) 7), 150L);
                return;
            default:
                em2[] em2VarArr = efcVar.x.f;
                int length = em2VarArr.length;
                while (i < length) {
                    em2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            em2[] em2VarArr2 = efcVar.x.f;
            if (i < em2VarArr2.length) {
                em2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
