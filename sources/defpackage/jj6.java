package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class jj6 implements Runnable {
    public final byte a;
    public final uk6 b;

    public jj6(uk6 uk6Var, byte b) {
        this.a = b;
        this.b = uk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uk6 uk6Var = this.b;
        switch (b) {
            case 0:
                uk6Var.N.m();
                return;
            case 1:
                uk6Var.O = null;
                uk6Var.P = null;
                uk6Var.o(true);
                uk6Var.e.n(null, null, uk6Var.f, null);
                kj1 kj1Var = uk6Var.n;
                d99 d99Var = uk6Var.K;
                kj1Var.setAnimation(d99Var);
                d99Var.I(0);
                uk6Var.M = true;
                return;
            case 2:
                uk6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = uk6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ul.G3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
