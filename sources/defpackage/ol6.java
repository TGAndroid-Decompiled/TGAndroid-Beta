package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ol6 implements Runnable {
    public final byte a;
    public final an6 b;

    public ol6(an6 an6Var, byte b) {
        this.a = b;
        this.b = an6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an6 an6Var = this.b;
        switch (b) {
            case 0:
                an6Var.N.m();
                return;
            case 1:
                an6Var.O = null;
                an6Var.P = null;
                an6Var.o(true);
                an6Var.e.n(null, null, an6Var.f, null);
                oj1 oj1Var = an6Var.n;
                gb9 gb9Var = an6Var.K;
                oj1Var.setAnimation(gb9Var);
                gb9Var.I(0);
                an6Var.M = true;
                return;
            case 2:
                an6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = an6Var.c;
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
