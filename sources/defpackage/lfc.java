package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class lfc implements Runnable {
    public final byte a;
    public final tfc b;

    public lfc(tfc tfcVar, byte b) {
        this.a = b;
        this.b = tfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        tfc tfcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = tfcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        tfcVar.c0[2].L(49);
                        tfcVar.c0[2].P(false, 0.0f);
                        tfcVar.a.d();
                        return;
                    }
                    tfcVar.G0(true);
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = tfcVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    tfcVar.n.requestFocus();
                    am.H3(tfcVar.n);
                    return;
                }
                return;
            case 2:
                xk6 xk6Var = tfcVar.s;
                if (xk6Var != null && xk6Var.getVisibility() == 0) {
                    tfcVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 3:
                if (tfcVar.d0 != null) {
                    tfcVar.G0(false);
                    return;
                }
                return;
            case 4:
                tfcVar.q0();
                return;
            case 5:
                am.g3(new lfc(tfcVar, (byte) 7), 150L);
                return;
            case 6:
                tfcVar.J0();
                return;
            case 7:
                nm2[] nm2VarArr = tfcVar.s.f;
                int length = nm2VarArr.length;
                while (i < length) {
                    nm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            nm2[] nm2VarArr2 = tfcVar.s.f;
            if (i < nm2VarArr2.length) {
                nm2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
