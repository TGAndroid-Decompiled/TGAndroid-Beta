package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class an6 implements Runnable {
    public final byte a;
    public final bn6 b;

    public an6(bn6 bn6Var, byte b) {
        this.a = b;
        this.b = bn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bn6 bn6Var = this.b;
        switch (b) {
            case 0:
                hb9 hb9Var = bn6Var.h;
                hb9Var.getAnimatedDrawable().J(0, false, false);
                hb9Var.d();
                EditTextBoldCursor editTextBoldCursor = bn6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            default:
                bn6Var.b.requestFocus();
                return;
        }
    }
}
