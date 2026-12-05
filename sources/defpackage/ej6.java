package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ej6 implements Runnable {
    public final byte a;
    public final pk6 b;

    public ej6(pk6 pk6Var, byte b) {
        this.a = b;
        this.b = pk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pk6 pk6Var = this.b;
        switch (b) {
            case 0:
                pk6Var.N.m();
                return;
            case 1:
                pk6Var.O = null;
                pk6Var.P = null;
                pk6Var.o(true);
                pk6Var.e.n(null, null, pk6Var.f, null);
                ej1 ej1Var = pk6Var.n;
                u89 u89Var = pk6Var.K;
                ej1Var.setAnimation(u89Var);
                u89Var.I(0);
                pk6Var.M = true;
                return;
            case 2:
                pk6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = pk6Var.c;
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
