package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class fcc implements Runnable {
    public final byte a;
    public final pcc b;

    public fcc(pcc pccVar, byte b) {
        this.a = b;
        this.b = pccVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        pcc pccVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = pccVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        pccVar.g0[2].K(49);
                        pccVar.g0[2].O(false, 0.0f);
                        pccVar.a.d();
                        return;
                    }
                    pccVar.J0(true);
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = pccVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    pccVar.n.requestFocus();
                    gl.F3(pccVar.n);
                    return;
                }
                return;
            case 3:
                ii6 ii6Var = pccVar.x;
                if (ii6Var != null && ii6Var.getVisibility() == 0) {
                    pccVar.x.f[0].requestFocus();
                    return;
                }
                return;
            case 4:
                if (pccVar.h0 != null) {
                    pccVar.J0(false);
                    return;
                }
                return;
            case 5:
                pccVar.u0();
                return;
            case 6:
                gl.e3(new fcc(pccVar, (byte) 7), 150L);
                return;
            default:
                rl2[] rl2VarArr = pccVar.x.f;
                int length = rl2VarArr.length;
                while (i < length) {
                    rl2VarArr[i].A(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            rl2[] rl2VarArr2 = pccVar.x.f;
            if (i < rl2VarArr2.length) {
                rl2VarArr2[i].A(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
