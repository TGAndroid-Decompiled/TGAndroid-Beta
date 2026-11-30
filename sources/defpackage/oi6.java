package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class oi6 implements Runnable {
    public final byte a;
    public final pi6 b;

    public oi6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                s59 s59Var = pi6Var.h;
                s59Var.getAnimatedDrawable().I(0, false, false);
                s59Var.d();
                EditTextBoldCursor editTextBoldCursor = pi6Var.b;
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                return;
            default:
                pi6Var.b.requestFocus();
                return;
        }
    }
}
