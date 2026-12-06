package defpackage;

import android.view.View;
public final class lo9 implements Runnable {
    public final byte a;
    public final op9 b;
    public final ql0 c;
    public final int d;

    public lo9(op9 op9Var, ql0 ql0Var, int i, byte b) {
        this.a = b;
        this.b = op9Var;
        this.c = ql0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        ql0 ql0Var = this.c;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                if (ql0Var != null) {
                    view = op9Var.J1(ql0Var);
                }
                if (view instanceof kt9) {
                    kt9 kt9Var = (kt9) view;
                    kt9Var.A();
                    kt9Var.getEditText().setSelection(Math.min(i, kt9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (ql0Var != null) {
                    view = op9Var.J1(ql0Var);
                }
                if (view instanceof kt9) {
                    kt9 kt9Var2 = (kt9) view;
                    kt9Var2.A();
                    kt9Var2.getEditText().setSelection(Math.min(i, kt9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = op9Var.J1(ql0Var);
                if (J1 instanceof kt9) {
                    kt9 kt9Var3 = (kt9) J1;
                    kt9Var3.A();
                    kt9Var3.getEditText().setSelection(Math.max(0, Math.min(i, kt9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = op9Var.J1(ql0Var);
                if (J12 instanceof kt9) {
                    kt9 kt9Var4 = (kt9) J12;
                    kt9Var4.A();
                    kt9Var4.getEditText().setSelection(Math.max(0, Math.min(i, kt9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = op9Var.J1(ql0Var);
                if (J13 instanceof kt9) {
                    kt9 kt9Var5 = (kt9) J13;
                    kt9Var5.A();
                    kt9Var5.getEditText().setSelection(Math.max(0, Math.min(i, kt9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = op9Var.J1(ql0Var);
                if (J14 instanceof kt9) {
                    kt9 kt9Var6 = (kt9) J14;
                    kt9Var6.A();
                    kt9Var6.getEditText().setSelection(Math.max(0, Math.min(i, kt9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
