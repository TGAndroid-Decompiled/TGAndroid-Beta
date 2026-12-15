package defpackage;

import android.view.View;
public final class hq9 implements Runnable {
    public final byte a;
    public final jr9 b;
    public final wl0 c;
    public final int d;

    public hq9(jr9 jr9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        wl0 wl0Var = this.c;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                if (wl0Var != null) {
                    view = jr9Var.J1(wl0Var);
                }
                if (view instanceof fv9) {
                    fv9 fv9Var = (fv9) view;
                    fv9Var.A();
                    fv9Var.getEditText().setSelection(Math.min(i, fv9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (wl0Var != null) {
                    view = jr9Var.J1(wl0Var);
                }
                if (view instanceof fv9) {
                    fv9 fv9Var2 = (fv9) view;
                    fv9Var2.A();
                    fv9Var2.getEditText().setSelection(Math.min(i, fv9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = jr9Var.J1(wl0Var);
                if (J1 instanceof fv9) {
                    fv9 fv9Var3 = (fv9) J1;
                    fv9Var3.A();
                    fv9Var3.getEditText().setSelection(Math.max(0, Math.min(i, fv9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = jr9Var.J1(wl0Var);
                if (J12 instanceof fv9) {
                    fv9 fv9Var4 = (fv9) J12;
                    fv9Var4.A();
                    fv9Var4.getEditText().setSelection(Math.max(0, Math.min(i, fv9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = jr9Var.J1(wl0Var);
                if (J13 instanceof fv9) {
                    fv9 fv9Var5 = (fv9) J13;
                    fv9Var5.A();
                    fv9Var5.getEditText().setSelection(Math.max(0, Math.min(i, fv9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = jr9Var.J1(wl0Var);
                if (J14 instanceof fv9) {
                    fv9 fv9Var6 = (fv9) J14;
                    fv9Var6.A();
                    fv9Var6.getEditText().setSelection(Math.max(0, Math.min(i, fv9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
