package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class jl6 implements Runnable {
    public final byte a;
    public final vm6 b;

    public jl6(vm6 vm6Var, byte b) {
        this.a = b;
        this.b = vm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vm6 vm6Var = this.b;
        switch (b) {
            case 0:
                vm6Var.N.m();
                return;
            case 1:
                vm6Var.O = null;
                vm6Var.P = null;
                vm6Var.o(true);
                vm6Var.e.n(null, null, vm6Var.f, null);
                oj1 oj1Var = vm6Var.n;
                ab9 ab9Var = vm6Var.K;
                oj1Var.setAnimation(ab9Var);
                ab9Var.I(0);
                vm6Var.M = true;
                return;
            case 2:
                vm6Var.M = true;
                return;
            default:
                EditTextBoldCursor editTextBoldCursor = vm6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursor);
                    return;
                }
                return;
        }
    }
}
