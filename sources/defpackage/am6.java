package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class am6 implements Runnable {
    public final byte a;
    public final nn6 b;

    public am6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.O.m();
                return;
            case 1:
                nn6Var.P = null;
                nn6Var.Q = null;
                nn6Var.o(true);
                nn6Var.e.n(null, null, nn6Var.f, null);
                lj1 lj1Var = nn6Var.n;
                cd9 cd9Var = nn6Var.L;
                lj1Var.setAnimation(cd9Var);
                cd9Var.I(0);
                nn6Var.N = true;
                return;
            case 2:
                nn6Var.N = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = nn6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.I3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
