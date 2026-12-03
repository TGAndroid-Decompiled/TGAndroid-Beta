package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class hk6 implements Runnable {
    public final byte a;
    public final ik6 b;

    public hk6(ik6 ik6Var, byte b) {
        this.a = b;
        this.b = ik6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ik6 ik6Var = this.b;
        switch (b) {
            case 0:
                o79 o79Var = ik6Var.h;
                o79Var.getAnimatedDrawable().J(0, false, false);
                o79Var.d();
                EditTextBoldCursor editTextBoldCursor = ik6Var.b;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            default:
                ik6Var.b.requestFocus();
                return;
        }
    }
}
