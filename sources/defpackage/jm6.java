package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class jm6 implements Runnable {
    public final byte a;
    public final xn6 b;

    public jm6(xn6 xn6Var, byte b) {
        this.a = b;
        this.b = xn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xn6 xn6Var = this.b;
        switch (b) {
            case 0:
                xn6Var.R.m();
                return;
            case 1:
                xn6Var.S = null;
                xn6Var.T = null;
                xn6Var.o(true);
                xn6Var.e.m(null, null, xn6Var.f, null);
                rj1 rj1Var = xn6Var.n;
                ic9 ic9Var = xn6Var.O;
                rj1Var.setAnimation(ic9Var);
                ic9Var.I(0);
                xn6Var.Q = true;
                return;
            case 2:
                xn6Var.Q = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = xn6Var.c;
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
