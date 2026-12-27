package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class vr6 implements Runnable {
    public final byte a;
    public final jt6 b;

    public vr6(jt6 jt6Var, byte b) {
        this.a = b;
        this.b = jt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jt6 jt6Var = this.b;
        switch (b) {
            case 0:
                jt6Var.R.m();
                return;
            case 1:
                jt6Var.S = null;
                jt6Var.T = null;
                jt6Var.o(true);
                jt6Var.e.m(null, null, jt6Var.f, null);
                bl1 bl1Var = jt6Var.n;
                qj9 qj9Var = jt6Var.O;
                bl1Var.setAnimation(qj9Var);
                qj9Var.I(0);
                jt6Var.Q = true;
                return;
            case 2:
                jt6Var.Q = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = jt6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    an.J3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
