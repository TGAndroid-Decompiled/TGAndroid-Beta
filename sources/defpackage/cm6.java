package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class cm6 implements Runnable {
    public final byte a;
    public final dm6 b;

    public cm6(dm6 dm6Var, byte b) {
        this.a = b;
        this.b = dm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                la9 la9Var = dm6Var.h;
                la9Var.getAnimatedDrawable().J(0, false, false);
                la9Var.d();
                EditTextBoldCursor editTextBoldCursor = dm6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            default:
                dm6Var.b.requestFocus();
                return;
        }
    }
}
