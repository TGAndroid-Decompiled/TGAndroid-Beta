package defpackage;

import android.view.View;
public final class tj9 implements Runnable {
    public final byte a;
    public final xk9 b;
    public final mk0 c;
    public final int d;

    public tj9(xk9 xk9Var, mk0 mk0Var, int i, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = mk0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        mk0 mk0Var = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                if (mk0Var != null) {
                    view = xk9Var.F1(mk0Var);
                }
                if (view instanceof so9) {
                    so9 so9Var = (so9) view;
                    so9Var.A();
                    so9Var.getEditText().setSelection(Math.min(i, so9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (mk0Var != null) {
                    view = xk9Var.F1(mk0Var);
                }
                if (view instanceof so9) {
                    so9 so9Var2 = (so9) view;
                    so9Var2.A();
                    so9Var2.getEditText().setSelection(Math.min(i, so9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View F1 = xk9Var.F1(mk0Var);
                if (F1 instanceof so9) {
                    so9 so9Var3 = (so9) F1;
                    so9Var3.A();
                    so9Var3.getEditText().setSelection(Math.max(0, Math.min(i, so9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View F12 = xk9Var.F1(mk0Var);
                if (F12 instanceof so9) {
                    so9 so9Var4 = (so9) F12;
                    so9Var4.A();
                    so9Var4.getEditText().setSelection(Math.max(0, Math.min(i, so9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View F13 = xk9Var.F1(mk0Var);
                if (F13 instanceof so9) {
                    so9 so9Var5 = (so9) F13;
                    so9Var5.A();
                    so9Var5.getEditText().setSelection(Math.max(0, Math.min(i, so9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View F14 = xk9Var.F1(mk0Var);
                if (F14 instanceof so9) {
                    so9 so9Var6 = (so9) F14;
                    so9Var6.A();
                    so9Var6.getEditText().setSelection(Math.max(0, Math.min(i, so9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
