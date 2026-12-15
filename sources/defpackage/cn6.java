package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class cn6 implements Runnable {
    public final byte a;
    public final dn6 b;

    public cn6(dn6 dn6Var, byte b) {
        this.a = b;
        this.b = dn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dn6 dn6Var = this.b;
        switch (b) {
            case 0:
                jb9 jb9Var = dn6Var.h;
                jb9Var.getAnimatedDrawable().J(0, false, false);
                jb9Var.d();
                EditTextBoldCursor editTextBoldCursor = dn6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            default:
                dn6Var.b.requestFocus();
                return;
        }
    }
}
