package defpackage;

import android.view.View;
public final class dq9 implements Runnable {
    public final byte a;
    public final gr9 b;
    public final wl0 c;
    public final int d;

    public dq9(gr9 gr9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        wl0 wl0Var = this.c;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                if (wl0Var != null) {
                    view = gr9Var.J1(wl0Var);
                }
                if (view instanceof cv9) {
                    cv9 cv9Var = (cv9) view;
                    cv9Var.A();
                    cv9Var.getEditText().setSelection(Math.min(i, cv9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (wl0Var != null) {
                    view = gr9Var.J1(wl0Var);
                }
                if (view instanceof cv9) {
                    cv9 cv9Var2 = (cv9) view;
                    cv9Var2.A();
                    cv9Var2.getEditText().setSelection(Math.min(i, cv9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = gr9Var.J1(wl0Var);
                if (J1 instanceof cv9) {
                    cv9 cv9Var3 = (cv9) J1;
                    cv9Var3.A();
                    cv9Var3.getEditText().setSelection(Math.max(0, Math.min(i, cv9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = gr9Var.J1(wl0Var);
                if (J12 instanceof cv9) {
                    cv9 cv9Var4 = (cv9) J12;
                    cv9Var4.A();
                    cv9Var4.getEditText().setSelection(Math.max(0, Math.min(i, cv9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = gr9Var.J1(wl0Var);
                if (J13 instanceof cv9) {
                    cv9 cv9Var5 = (cv9) J13;
                    cv9Var5.A();
                    cv9Var5.getEditText().setSelection(Math.max(0, Math.min(i, cv9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = gr9Var.J1(wl0Var);
                if (J14 instanceof cv9) {
                    cv9 cv9Var6 = (cv9) J14;
                    cv9Var6.A();
                    cv9Var6.getEditText().setSelection(Math.max(0, Math.min(i, cv9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
