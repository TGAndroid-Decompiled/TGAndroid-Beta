package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class fk6 implements Runnable {
    public final byte a;
    public final gk6 b;

    public fk6(gk6 gk6Var, byte b) {
        this.a = b;
        this.b = gk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gk6 gk6Var = this.b;
        switch (b) {
            case 0:
                n79 n79Var = gk6Var.h;
                n79Var.getAnimatedDrawable().J(0, false, false);
                n79Var.d();
                EditTextBoldCursor editTextBoldCursor = gk6Var.b;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            default:
                gk6Var.b.requestFocus();
                return;
        }
    }
}
