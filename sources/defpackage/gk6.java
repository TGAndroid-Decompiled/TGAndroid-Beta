package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class gk6 implements Runnable {
    public final byte a;
    public final hk6 b;

    public gk6(hk6 hk6Var, byte b) {
        this.a = b;
        this.b = hk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hk6 hk6Var = this.b;
        switch (b) {
            case 0:
                o79 o79Var = hk6Var.h;
                o79Var.getAnimatedDrawable().I(0, false, false);
                o79Var.d();
                EditTextBoldCursor editTextBoldCursor = hk6Var.b;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            default:
                hk6Var.b.requestFocus();
                return;
        }
    }
}
