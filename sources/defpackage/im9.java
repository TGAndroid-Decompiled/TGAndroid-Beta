package defpackage;

import android.view.View;
public final class im9 implements Runnable {
    public final byte a;
    public final en9 b;
    public final xk0 c;

    public im9(en9 en9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = en9Var;
        this.c = xk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                View I1 = en9Var.I1(xk0Var);
                if (I1 instanceof ar9) {
                    ar9 ar9Var = (ar9) I1;
                    ar9Var.A();
                    ar9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                en9Var.f3(xk0Var);
                return;
            case 2:
                en9Var.f3(xk0Var);
                return;
            case 3:
                en9Var.g3(xk0Var);
                return;
            case 4:
                en9Var.f3(xk0Var);
                return;
            default:
                en9Var.f3(xk0Var);
                return;
        }
    }
}
