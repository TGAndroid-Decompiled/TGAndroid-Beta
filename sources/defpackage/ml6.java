package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ml6 implements Runnable {
    public final byte a;
    public final ym6 b;

    public ml6(ym6 ym6Var, byte b) {
        this.a = b;
        this.b = ym6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym6 ym6Var = this.b;
        switch (b) {
            case 0:
                ym6Var.N.m();
                return;
            case 1:
                ym6Var.O = null;
                ym6Var.P = null;
                ym6Var.o(true);
                ym6Var.e.n(null, null, ym6Var.f, null);
                oj1 oj1Var = ym6Var.n;
                eb9 eb9Var = ym6Var.K;
                oj1Var.setAnimation(eb9Var);
                eb9Var.I(0);
                ym6Var.M = true;
                return;
            case 2:
                ym6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = ym6Var.c;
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
