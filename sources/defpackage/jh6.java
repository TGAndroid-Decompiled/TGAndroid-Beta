package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class jh6 implements Runnable {
    public final byte a;
    public final kh6 b;

    public jh6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                m49 m49Var = kh6Var.h;
                m49Var.getAnimatedDrawable().I(0, false, false);
                m49Var.d();
                EditTextBoldCursor editTextBoldCursor = kh6Var.b;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            default:
                kh6Var.b.requestFocus();
                return;
        }
    }
}
