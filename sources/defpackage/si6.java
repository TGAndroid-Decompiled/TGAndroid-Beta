package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class si6 implements Runnable {
    public final byte a;
    public final dk6 b;

    public si6(dk6 dk6Var, byte b) {
        this.a = b;
        this.b = dk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dk6 dk6Var = this.b;
        switch (b) {
            case 0:
                dk6Var.N.m();
                return;
            case 1:
                dk6Var.O = null;
                dk6Var.P = null;
                dk6Var.o(true);
                dk6Var.e.n(null, null, dk6Var.f, null);
                ej1 ej1Var = dk6Var.n;
                k79 k79Var = dk6Var.K;
                ej1Var.setAnimation(k79Var);
                k79Var.I(0);
                dk6Var.M = true;
                return;
            case 2:
                dk6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = dk6Var.c;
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
