package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ok6 implements Runnable {
    public final byte a;
    public final am6 b;

    public ok6(am6 am6Var, byte b) {
        this.a = b;
        this.b = am6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        am6 am6Var = this.b;
        switch (b) {
            case 0:
                am6Var.N.m();
                return;
            case 1:
                am6Var.O = null;
                am6Var.P = null;
                am6Var.o(true);
                am6Var.e.n(null, null, am6Var.f, null);
                oj1 oj1Var = am6Var.n;
                ia9 ia9Var = am6Var.K;
                oj1Var.setAnimation(ia9Var);
                ia9Var.I(0);
                am6Var.M = true;
                return;
            case 2:
                am6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = am6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
