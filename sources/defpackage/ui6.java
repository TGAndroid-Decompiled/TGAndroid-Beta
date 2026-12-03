package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ui6 implements Runnable {
    public final byte a;
    public final fk6 b;

    public ui6(fk6 fk6Var, byte b) {
        this.a = b;
        this.b = fk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                fk6Var.N.m();
                return;
            case 1:
                fk6Var.O = null;
                fk6Var.P = null;
                fk6Var.o(true);
                fk6Var.e.n(null, null, fk6Var.f, null);
                fj1 fj1Var = fk6Var.n;
                l79 l79Var = fk6Var.K;
                fj1Var.setAnimation(l79Var);
                l79Var.I(0);
                fk6Var.M = true;
                return;
            case 2:
                fk6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = fk6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pl.G3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
