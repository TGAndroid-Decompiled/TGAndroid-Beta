package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class dbc implements Runnable {
    public final byte a;
    public final nbc b;

    public dbc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = nbcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        nbcVar.g0[2].K(49);
                        nbcVar.g0[2].O(false, 0.0f);
                        nbcVar.a.d();
                        return;
                    }
                    nbcVar.J0(true);
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = nbcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    nbcVar.n.requestFocus();
                    hl.F3(nbcVar.n);
                    return;
                }
                return;
            case 3:
                lh6 lh6Var = nbcVar.x;
                if (lh6Var != null && lh6Var.getVisibility() == 0) {
                    nbcVar.x.f[0].requestFocus();
                    return;
                }
                return;
            case 4:
                if (nbcVar.h0 != null) {
                    nbcVar.J0(false);
                    return;
                }
                return;
            case 5:
                nbcVar.u0();
                return;
            case 6:
                hl.e3(new dbc(nbcVar, (byte) 7), 150L);
                return;
            default:
                yk2[] yk2VarArr = nbcVar.x.f;
                int length = yk2VarArr.length;
                while (i < length) {
                    yk2VarArr[i].A(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            yk2[] yk2VarArr2 = nbcVar.x.f;
            if (i < yk2VarArr2.length) {
                yk2VarArr2[i].A(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
