package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class lt6 implements Runnable {
    public final byte a;
    public final mt6 b;

    public lt6(mt6 mt6Var, byte b) {
        this.a = b;
        this.b = mt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mt6 mt6Var = this.b;
        switch (b) {
            case 0:
                tj9 tj9Var = mt6Var.h;
                tj9Var.getAnimatedDrawable().J(0, false, false);
                tj9Var.d();
                EditTextBoldCursor editTextBoldCursor = mt6Var.b;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                return;
            default:
                mt6Var.b.requestFocus();
                return;
        }
    }
}
