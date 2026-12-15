package defpackage;

import android.view.View;
public final class iq9 implements Runnable {
    public final byte a;
    public final kr9 b;
    public final wl0 c;
    public final int d;

    public iq9(kr9 kr9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = kr9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        wl0 wl0Var = this.c;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                if (wl0Var != null) {
                    view = kr9Var.J1(wl0Var);
                }
                if (view instanceof gv9) {
                    gv9 gv9Var = (gv9) view;
                    gv9Var.A();
                    gv9Var.getEditText().setSelection(Math.min(i, gv9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (wl0Var != null) {
                    view = kr9Var.J1(wl0Var);
                }
                if (view instanceof gv9) {
                    gv9 gv9Var2 = (gv9) view;
                    gv9Var2.A();
                    gv9Var2.getEditText().setSelection(Math.min(i, gv9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = kr9Var.J1(wl0Var);
                if (J1 instanceof gv9) {
                    gv9 gv9Var3 = (gv9) J1;
                    gv9Var3.A();
                    gv9Var3.getEditText().setSelection(Math.max(0, Math.min(i, gv9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = kr9Var.J1(wl0Var);
                if (J12 instanceof gv9) {
                    gv9 gv9Var4 = (gv9) J12;
                    gv9Var4.A();
                    gv9Var4.getEditText().setSelection(Math.max(0, Math.min(i, gv9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = kr9Var.J1(wl0Var);
                if (J13 instanceof gv9) {
                    gv9 gv9Var5 = (gv9) J13;
                    gv9Var5.A();
                    gv9Var5.getEditText().setSelection(Math.max(0, Math.min(i, gv9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = kr9Var.J1(wl0Var);
                if (J14 instanceof gv9) {
                    gv9 gv9Var6 = (gv9) J14;
                    gv9Var6.A();
                    gv9Var6.getEditText().setSelection(Math.max(0, Math.min(i, gv9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
