package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class mj6 implements Runnable {
    public final byte a;
    public final nj6 b;

    public mj6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                u69 u69Var = nj6Var.h;
                u69Var.getAnimatedDrawable().I(0, false, false);
                u69Var.d();
                EditTextBoldCursor editTextBoldCursor = nj6Var.b;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            default:
                nj6Var.b.requestFocus();
                return;
        }
    }
}
