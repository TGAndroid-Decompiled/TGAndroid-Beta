package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class rg6 implements Runnable {
    public final byte a;
    public final di6 b;

    public rg6(di6 di6Var, byte b) {
        this.a = b;
        this.b = di6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        di6 di6Var = this.b;
        switch (b) {
            case 0:
                di6Var.N.m();
                return;
            case 1:
                di6Var.O = null;
                di6Var.P = null;
                di6Var.o(true);
                di6Var.e.n(null, null, di6Var.f, null);
                dj1 dj1Var = di6Var.n;
                q49 q49Var = di6Var.K;
                dj1Var.setAnimation(q49Var);
                q49Var.H(0);
                di6Var.M = true;
                return;
            case 2:
                di6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = di6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    hm.E3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
