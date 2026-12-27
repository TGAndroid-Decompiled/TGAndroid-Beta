package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class pbe implements Runnable {
    public final byte a;
    public final ybe b;

    public pbe(ybe ybeVar, byte b) {
        this.a = b;
        this.b = ybeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ybe ybeVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = ybeVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() != 0) {
                        ybeVar.f0[2].L(49);
                        ybeVar.f0[2].P(false, 0.0f);
                        ybeVar.a.d();
                        return;
                    }
                    ybeVar.N0(true);
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = ybeVar.n;
                if (editTextBoldCursor2 != null && editTextBoldCursor2.getVisibility() == 0) {
                    ybeVar.n.requestFocus();
                    an.J3(ybeVar.n);
                    return;
                }
                return;
            case 2:
                gs6 gs6Var = ybeVar.s;
                if (gs6Var != null && gs6Var.getVisibility() == 0) {
                    ybeVar.s.f[0].requestFocus();
                    return;
                }
                return;
            case 3:
                if (ybeVar.g0 != null) {
                    ybeVar.N0(false);
                    return;
                }
                return;
            case 4:
                ybeVar.x0();
                return;
            case 5:
                an.i3(new pbe(ybeVar, (byte) 7), 150L);
                return;
            case 6:
                ybeVar.Q0();
                return;
            case 7:
                wo2[] wo2VarArr = ybeVar.s.f;
                int length = wo2VarArr.length;
                while (i < length) {
                    wo2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            wo2[] wo2VarArr2 = ybeVar.s.f;
            if (i < wo2VarArr2.length) {
                wo2VarArr2[i].B(0.0f);
                i++;
            } else {
                return;
            }
        }
    }
}
