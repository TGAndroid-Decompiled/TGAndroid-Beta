package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class cs6 implements Runnable {
    public final byte a;
    public final qt6 b;

    public cs6(qt6 qt6Var, byte b) {
        this.a = b;
        this.b = qt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qt6 qt6Var = this.b;
        switch (b) {
            case 0:
                qt6Var.R.m();
                return;
            case 1:
                qt6Var.S = null;
                qt6Var.T = null;
                qt6Var.o(true);
                qt6Var.e.m(null, null, qt6Var.f, null);
                hl1 hl1Var = qt6Var.n;
                vj9 vj9Var = qt6Var.O;
                hl1Var.setAnimation(vj9Var);
                vj9Var.I(0);
                qt6Var.Q = true;
                return;
            case 2:
                qt6Var.Q = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = qt6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    cn.I3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
