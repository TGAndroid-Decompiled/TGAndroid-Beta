package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class si6 implements Runnable {
    public final byte a;
    public final gk6 b;

    public si6(gk6 gk6Var, byte b) {
        this.a = b;
        this.b = gk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gk6 gk6Var = this.b;
        switch (b) {
            case 0:
                gk6Var.R.m();
                return;
            case 1:
                gk6Var.S = null;
                gk6Var.T = null;
                gk6Var.o(true);
                gk6Var.e.n(null, null, gk6Var.f, null);
                aj1 aj1Var = gk6Var.n;
                a79 a79Var = gk6Var.O;
                aj1Var.setAnimation(a79Var);
                a79Var.I(0);
                gk6Var.Q = true;
                return;
            case 2:
                gk6Var.Q = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = gk6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pm.J3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
