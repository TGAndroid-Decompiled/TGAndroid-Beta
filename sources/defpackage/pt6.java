package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class pt6 implements Runnable {
    public final byte a;
    public final qt6 b;

    public pt6(qt6 qt6Var, byte b) {
        this.a = b;
        this.b = qt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qt6 qt6Var = this.b;
        switch (b) {
            case 0:
                yi9 yi9Var = qt6Var.h;
                yi9Var.getAnimatedDrawable().J(0, false, false);
                yi9Var.d();
                EditTextBoldCursor editTextBoldCursor = qt6Var.b;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                return;
            default:
                qt6Var.b.requestFocus();
                return;
        }
    }
}
