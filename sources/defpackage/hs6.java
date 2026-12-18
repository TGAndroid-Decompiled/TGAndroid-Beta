package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class hs6 implements Runnable {
    public final byte a;
    public final is6 b;

    public hs6(is6 is6Var, byte b) {
        this.a = b;
        this.b = is6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        is6 is6Var = this.b;
        switch (b) {
            case 0:
                ei9 ei9Var = is6Var.h;
                ei9Var.getAnimatedDrawable().J(0, false, false);
                ei9Var.d();
                EditTextBoldCursor editTextBoldCursor = is6Var.b;
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                return;
            default:
                is6Var.b.requestFocus();
                return;
        }
    }
}
