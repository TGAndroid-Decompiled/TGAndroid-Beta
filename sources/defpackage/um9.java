package defpackage;

import android.view.View;
public final class um9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final kl0 c;
    public final int d;

    public um9(xn9 xn9Var, kl0 kl0Var, int i, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = kl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        kl0 kl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                if (kl0Var != null) {
                    view = xn9Var.J1(kl0Var);
                }
                if (view instanceof ur9) {
                    ur9 ur9Var = (ur9) view;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(Math.min(i, ur9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (kl0Var != null) {
                    view = xn9Var.J1(kl0Var);
                }
                if (view instanceof ur9) {
                    ur9 ur9Var2 = (ur9) view;
                    ur9Var2.A();
                    ur9Var2.getEditText().setSelection(Math.min(i, ur9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = xn9Var.J1(kl0Var);
                if (J1 instanceof ur9) {
                    ur9 ur9Var3 = (ur9) J1;
                    ur9Var3.A();
                    ur9Var3.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = xn9Var.J1(kl0Var);
                if (J12 instanceof ur9) {
                    ur9 ur9Var4 = (ur9) J12;
                    ur9Var4.A();
                    ur9Var4.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = xn9Var.J1(kl0Var);
                if (J13 instanceof ur9) {
                    ur9 ur9Var5 = (ur9) J13;
                    ur9Var5.A();
                    ur9Var5.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = xn9Var.J1(kl0Var);
                if (J14 instanceof ur9) {
                    ur9 ur9Var6 = (ur9) J14;
                    ur9Var6.A();
                    ur9Var6.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
