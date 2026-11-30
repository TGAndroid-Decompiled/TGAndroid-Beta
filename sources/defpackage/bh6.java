package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class bh6 implements Runnable {
    public final byte a;
    public final mi6 b;

    public bh6(mi6 mi6Var, byte b) {
        this.a = b;
        this.b = mi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mi6 mi6Var = this.b;
        switch (b) {
            case 0:
                mi6Var.N.m();
                return;
            case 1:
                mi6Var.O = null;
                mi6Var.P = null;
                mi6Var.o(true);
                mi6Var.e.n(null, null, mi6Var.f, null);
                fi1 fi1Var = mi6Var.n;
                p59 p59Var = mi6Var.K;
                fi1Var.setAnimation(p59Var);
                p59Var.H(0);
                mi6Var.M = true;
                return;
            case 2:
                mi6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = mi6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    hl.F3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
