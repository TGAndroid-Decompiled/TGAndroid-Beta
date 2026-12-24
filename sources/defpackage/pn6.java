package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class pn6 implements Runnable {
    public final byte a;
    public final qn6 b;

    public pn6(qn6 qn6Var, byte b) {
        this.a = b;
        this.b = qn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qn6 qn6Var = this.b;
        switch (b) {
            case 0:
                fd9 fd9Var = qn6Var.h;
                fd9Var.getAnimatedDrawable().J(0, false, false);
                fd9Var.d();
                EditTextBoldCursor editTextBoldCursor = qn6Var.b;
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                return;
            default:
                qn6Var.b.requestFocus();
                return;
        }
    }
}
