package defpackage;

import android.view.View;
public final class dm9 implements Runnable {
    public final byte a;
    public final hn9 b;
    public final xk0 c;
    public final int d;

    public dm9(hn9 hn9Var, xk0 xk0Var, int i, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = xk0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        xk0 xk0Var = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                if (xk0Var != null) {
                    view = hn9Var.I1(xk0Var);
                }
                if (view instanceof dr9) {
                    dr9 dr9Var = (dr9) view;
                    dr9Var.A();
                    dr9Var.getEditText().setSelection(Math.min(i, dr9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (xk0Var != null) {
                    view = hn9Var.I1(xk0Var);
                }
                if (view instanceof dr9) {
                    dr9 dr9Var2 = (dr9) view;
                    dr9Var2.A();
                    dr9Var2.getEditText().setSelection(Math.min(i, dr9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View I1 = hn9Var.I1(xk0Var);
                if (I1 instanceof dr9) {
                    dr9 dr9Var3 = (dr9) I1;
                    dr9Var3.A();
                    dr9Var3.getEditText().setSelection(Math.max(0, Math.min(i, dr9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View I12 = hn9Var.I1(xk0Var);
                if (I12 instanceof dr9) {
                    dr9 dr9Var4 = (dr9) I12;
                    dr9Var4.A();
                    dr9Var4.getEditText().setSelection(Math.max(0, Math.min(i, dr9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View I13 = hn9Var.I1(xk0Var);
                if (I13 instanceof dr9) {
                    dr9 dr9Var5 = (dr9) I13;
                    dr9Var5.A();
                    dr9Var5.getEditText().setSelection(Math.max(0, Math.min(i, dr9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View I14 = hn9Var.I1(xk0Var);
                if (I14 instanceof dr9) {
                    dr9 dr9Var6 = (dr9) I14;
                    dr9Var6.A();
                    dr9Var6.getEditText().setSelection(Math.max(0, Math.min(i, dr9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
