package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class bm6 implements Runnable {
    public final byte a;
    public final cm6 b;

    public bm6(cm6 cm6Var, byte b) {
        this.a = b;
        this.b = cm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cm6 cm6Var = this.b;
        switch (b) {
            case 0:
                ca9 ca9Var = cm6Var.h;
                ca9Var.getAnimatedDrawable().J(0, false, false);
                ca9Var.d();
                EditTextBoldCursor editTextBoldCursor = cm6Var.b;
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                return;
            default:
                cm6Var.b.requestFocus();
                return;
        }
    }
}
