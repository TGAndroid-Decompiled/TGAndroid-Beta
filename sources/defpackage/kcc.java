package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class kcc implements Runnable {
    public final byte a;
    public final ucc b;

    public kcc(ucc uccVar, byte b) {
        this.a = b;
        this.b = uccVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = uccVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        uccVar.g0[2].K(49);
                        uccVar.g0[2].O(false, 0.0f);
                        uccVar.a.d();
                        return;
                    }
                    uccVar.K0(true);
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = uccVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    uccVar.n.requestFocus();
                    gl.F3(uccVar.n);
                    return;
                }
                return;
            case 3:
                ii6 ii6Var = uccVar.x;
                if (ii6Var != null && ii6Var.getVisibility() == 0) {
                    uccVar.x.f[0].requestFocus();
                    return;
                }
                return;
            case 4:
                if (uccVar.h0 != null) {
                    uccVar.K0(false);
                    return;
                }
                return;
            case 5:
                uccVar.v0();
                return;
            case 6:
                gl.e3(new kcc(uccVar, (byte) 7), 150L);
                return;
            default:
                rl2[] rl2VarArr = uccVar.x.f;
                int length = rl2VarArr.length;
                while (i < length) {
                    rl2VarArr[i].A(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            rl2[] rl2VarArr2 = uccVar.x.f;
            if (i < rl2VarArr2.length) {
                rl2VarArr2[i].A(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
