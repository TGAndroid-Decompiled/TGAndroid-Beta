package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ik6 implements Runnable {
    public final byte a;
    public final kk6 b;

    public ik6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                d79 d79Var = kk6Var.h;
                d79Var.getAnimatedDrawable().J(0, false, false);
                d79Var.d();
                EditTextBoldCursor editTextBoldCursor = kk6Var.b;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                return;
            default:
                kk6Var.b.requestFocus();
                return;
        }
    }
}
