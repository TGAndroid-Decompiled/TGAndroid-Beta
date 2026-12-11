package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class nk6 implements Runnable {
    public final byte a;
    public final zl6 b;

    public nk6(zl6 zl6Var, byte b) {
        this.a = b;
        this.b = zl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zl6 zl6Var = this.b;
        switch (b) {
            case 0:
                zl6Var.N.m();
                return;
            case 1:
                zl6Var.O = null;
                zl6Var.P = null;
                zl6Var.o(true);
                zl6Var.e.n(null, null, zl6Var.f, null);
                lj1 lj1Var = zl6Var.n;
                z99 z99Var = zl6Var.K;
                lj1Var.setAnimation(z99Var);
                z99Var.I(0);
                zl6Var.M = true;
                return;
            case 2:
                zl6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = zl6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    am.H3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
