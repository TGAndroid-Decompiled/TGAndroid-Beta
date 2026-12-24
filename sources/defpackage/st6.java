package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class st6 implements Runnable {
    public final byte a;
    public final tt6 b;

    public st6(tt6 tt6Var, byte b) {
        this.a = b;
        this.b = tt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tt6 tt6Var = this.b;
        switch (b) {
            case 0:
                yj9 yj9Var = tt6Var.h;
                yj9Var.getAnimatedDrawable().J(0, false, false);
                yj9Var.d();
                EditTextBoldCursor editTextBoldCursor = tt6Var.b;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                return;
            default:
                tt6Var.b.requestFocus();
                return;
        }
    }
}
