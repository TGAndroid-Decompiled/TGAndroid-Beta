package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class rk6 implements Runnable {
    public final byte a;
    public final sk6 b;

    public rk6(sk6 sk6Var, byte b) {
        this.a = b;
        this.b = sk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sk6 sk6Var = this.b;
        switch (b) {
            case 0:
                x89 x89Var = sk6Var.h;
                x89Var.getAnimatedDrawable().J(0, false, false);
                x89Var.d();
                EditTextBoldCursor editTextBoldCursor = sk6Var.b;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            default:
                sk6Var.b.requestFocus();
                return;
        }
    }
}
