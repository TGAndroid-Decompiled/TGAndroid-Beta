package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ll6 implements Runnable {
    public final byte a;
    public final xm6 b;

    public ll6(xm6 xm6Var, byte b) {
        this.a = b;
        this.b = xm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xm6 xm6Var = this.b;
        switch (b) {
            case 0:
                xm6Var.N.m();
                return;
            case 1:
                xm6Var.O = null;
                xm6Var.P = null;
                xm6Var.o(true);
                xm6Var.e.n(null, null, xm6Var.f, null);
                oj1 oj1Var = xm6Var.n;
                db9 db9Var = xm6Var.K;
                oj1Var.setAnimation(db9Var);
                db9Var.I(0);
                xm6Var.M = true;
                return;
            case 2:
                xm6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = xm6Var.c;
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
