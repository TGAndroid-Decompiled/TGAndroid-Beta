package defpackage;

import android.view.View;
public final class kq9 implements Runnable {
    public final byte a;
    public final mr9 b;
    public final wl0 c;
    public final int d;

    public kq9(mr9 mr9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = mr9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        wl0 wl0Var = this.c;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                if (wl0Var != null) {
                    view = mr9Var.J1(wl0Var);
                }
                if (view instanceof jv9) {
                    jv9 jv9Var = (jv9) view;
                    jv9Var.A();
                    jv9Var.getEditText().setSelection(Math.min(i, jv9Var.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (wl0Var != null) {
                    view = mr9Var.J1(wl0Var);
                }
                if (view instanceof jv9) {
                    jv9 jv9Var2 = (jv9) view;
                    jv9Var2.A();
                    jv9Var2.getEditText().setSelection(Math.min(i, jv9Var2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View J1 = mr9Var.J1(wl0Var);
                if (J1 instanceof jv9) {
                    jv9 jv9Var3 = (jv9) J1;
                    jv9Var3.A();
                    jv9Var3.getEditText().setSelection(Math.max(0, Math.min(i, jv9Var3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View J12 = mr9Var.J1(wl0Var);
                if (J12 instanceof jv9) {
                    jv9 jv9Var4 = (jv9) J12;
                    jv9Var4.A();
                    jv9Var4.getEditText().setSelection(Math.max(0, Math.min(i, jv9Var4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View J13 = mr9Var.J1(wl0Var);
                if (J13 instanceof jv9) {
                    jv9 jv9Var5 = (jv9) J13;
                    jv9Var5.A();
                    jv9Var5.getEditText().setSelection(Math.max(0, Math.min(i, jv9Var5.getEditText().length())));
                    return;
                }
                return;
            default:
                View J14 = mr9Var.J1(wl0Var);
                if (J14 instanceof jv9) {
                    jv9 jv9Var6 = (jv9) J14;
                    jv9Var6.A();
                    jv9Var6.getEditText().setSelection(Math.max(0, Math.min(i, jv9Var6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
