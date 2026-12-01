package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class lj6 implements Runnable {
    public final byte a;
    public final mj6 b;

    public lj6(mj6 mj6Var, byte b) {
        this.a = b;
        this.b = mj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mj6 mj6Var = this.b;
        switch (b) {
            case 0:
                w69 w69Var = mj6Var.h;
                w69Var.getAnimatedDrawable().I(0, false, false);
                w69Var.d();
                EditTextBoldCursor editTextBoldCursor = mj6Var.b;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            default:
                mj6Var.b.requestFocus();
                return;
        }
    }
}
