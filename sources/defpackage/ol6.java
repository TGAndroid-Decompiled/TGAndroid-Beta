package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ol6 implements Runnable {
    public final byte a;
    public final bn6 b;

    public ol6(bn6 bn6Var, byte b) {
        this.a = b;
        this.b = bn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bn6 bn6Var = this.b;
        switch (b) {
            case 0:
                bn6Var.R.m();
                return;
            case 1:
                bn6Var.S = null;
                bn6Var.T = null;
                bn6Var.o(true);
                bn6Var.e.m(null, null, bn6Var.f, null);
                qj1 qj1Var = bn6Var.n;
                pa9 pa9Var = bn6Var.O;
                qj1Var.setAnimation(pa9Var);
                pa9Var.I(0);
                bn6Var.Q = true;
                return;
            case 2:
                bn6Var.Q = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = bn6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    nm.J3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
