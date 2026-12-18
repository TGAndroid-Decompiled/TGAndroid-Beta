package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class tq6 implements Runnable {
    public final byte a;
    public final fs6 b;

    public tq6(fs6 fs6Var, byte b) {
        this.a = b;
        this.b = fs6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fs6 fs6Var = this.b;
        switch (b) {
            case 0:
                fs6Var.Q.m();
                return;
            case 1:
                fs6Var.R = null;
                fs6Var.S = null;
                fs6Var.o(true);
                fs6Var.e.m(null, null, fs6Var.f, null);
                ik1 ik1Var = fs6Var.n;
                bi9 bi9Var = fs6Var.N;
                ik1Var.setAnimation(bi9Var);
                bi9Var.I(0);
                fs6Var.P = true;
                return;
            case 2:
                fs6Var.P = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = fs6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    cm.H3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
