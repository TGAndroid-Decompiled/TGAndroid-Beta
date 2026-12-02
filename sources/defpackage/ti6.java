package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ti6 implements Runnable {
    public final byte a;
    public final ek6 b;

    public ti6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ek6Var.N.m();
                return;
            case 1:
                ek6Var.O = null;
                ek6Var.P = null;
                ek6Var.o(true);
                ek6Var.e.n(null, null, ek6Var.f, null);
                ej1 ej1Var = ek6Var.n;
                l79 l79Var = ek6Var.K;
                ej1Var.setAnimation(l79Var);
                l79Var.H(0);
                ek6Var.M = true;
                return;
            case 2:
                ek6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = ek6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ol.F3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
