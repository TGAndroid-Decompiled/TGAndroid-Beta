package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class dn6 implements Runnable {
    public final byte a;
    public final en6 b;

    public dn6(en6 en6Var, byte b) {
        this.a = b;
        this.b = en6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        en6 en6Var = this.b;
        switch (b) {
            case 0:
                sa9 sa9Var = en6Var.h;
                sa9Var.getAnimatedDrawable().J(0, false, false);
                sa9Var.d();
                EditTextBoldCursor editTextBoldCursor = en6Var.b;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                return;
            default:
                en6Var.b.requestFocus();
                return;
        }
    }
}
