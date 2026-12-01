package defpackage;

import android.view.View;
public final class em9 implements Runnable {
    public final byte a;
    public final in9 b;
    public final xk0 c;
    public final int d;

    public em9(in9 in9Var, xk0 xk0Var, int i, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = xk0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        xk0 xk0Var = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                if (xk0Var != null) {
                    view = in9Var.I1(xk0Var);
                }
                if (view instanceof er9) {
                    er9 er9Var = (er9) view;
                    er9Var.A();
                    er9Var.getEditText().setSelection(Math.min(i, er9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (xk0Var != null) {
                    view = in9Var.I1(xk0Var);
                }
                if (view instanceof er9) {
                    er9 er9Var2 = (er9) view;
                    er9Var2.A();
                    er9Var2.getEditText().setSelection(Math.min(i, er9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View I1 = in9Var.I1(xk0Var);
                if (I1 instanceof er9) {
                    er9 er9Var3 = (er9) I1;
                    er9Var3.A();
                    er9Var3.getEditText().setSelection(Math.max(0, Math.min(i, er9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View I12 = in9Var.I1(xk0Var);
                if (I12 instanceof er9) {
                    er9 er9Var4 = (er9) I12;
                    er9Var4.A();
                    er9Var4.getEditText().setSelection(Math.max(0, Math.min(i, er9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View I13 = in9Var.I1(xk0Var);
                if (I13 instanceof er9) {
                    er9 er9Var5 = (er9) I13;
                    er9Var5.A();
                    er9Var5.getEditText().setSelection(Math.max(0, Math.min(i, er9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View I14 = in9Var.I1(xk0Var);
                if (I14 instanceof er9) {
                    er9 er9Var6 = (er9) I14;
                    er9Var6.A();
                    er9Var6.getEditText().setSelection(Math.max(0, Math.min(i, er9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
