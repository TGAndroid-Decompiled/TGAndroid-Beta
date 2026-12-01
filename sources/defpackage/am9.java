package defpackage;

import android.view.View;
public final class am9 implements Runnable {
    public final byte a;
    public final en9 b;
    public final xk0 c;
    public final int d;

    public am9(en9 en9Var, xk0 xk0Var, int i, byte b) {
        this.a = b;
        this.b = en9Var;
        this.c = xk0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        xk0 xk0Var = this.c;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                if (xk0Var != null) {
                    view = en9Var.I1(xk0Var);
                }
                if (view instanceof ar9) {
                    ar9 ar9Var = (ar9) view;
                    ar9Var.A();
                    ar9Var.getEditText().setSelection(Math.min(i, ar9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (xk0Var != null) {
                    view = en9Var.I1(xk0Var);
                }
                if (view instanceof ar9) {
                    ar9 ar9Var2 = (ar9) view;
                    ar9Var2.A();
                    ar9Var2.getEditText().setSelection(Math.min(i, ar9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View I1 = en9Var.I1(xk0Var);
                if (I1 instanceof ar9) {
                    ar9 ar9Var3 = (ar9) I1;
                    ar9Var3.A();
                    ar9Var3.getEditText().setSelection(Math.max(0, Math.min(i, ar9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View I12 = en9Var.I1(xk0Var);
                if (I12 instanceof ar9) {
                    ar9 ar9Var4 = (ar9) I12;
                    ar9Var4.A();
                    ar9Var4.getEditText().setSelection(Math.max(0, Math.min(i, ar9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View I13 = en9Var.I1(xk0Var);
                if (I13 instanceof ar9) {
                    ar9 ar9Var5 = (ar9) I13;
                    ar9Var5.A();
                    ar9Var5.getEditText().setSelection(Math.max(0, Math.min(i, ar9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View I14 = en9Var.I1(xk0Var);
                if (I14 instanceof ar9) {
                    ar9 ar9Var6 = (ar9) I14;
                    ar9Var6.A();
                    ar9Var6.getEditText().setSelection(Math.max(0, Math.min(i, ar9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
