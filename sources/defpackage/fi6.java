package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class fi6 implements Runnable {
    public final byte a;
    public final gi6 b;

    public fi6(gi6 gi6Var, byte b) {
        this.a = b;
        this.b = gi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gi6 gi6Var = this.b;
        switch (b) {
            case 0:
                t49 t49Var = gi6Var.h;
                t49Var.getAnimatedDrawable().I(0, false, false);
                t49Var.d();
                EditTextBoldCursor editTextBoldCursor = gi6Var.b;
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                return;
            default:
                gi6Var.b.requestFocus();
                return;
        }
    }
}
