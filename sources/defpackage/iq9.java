package defpackage;

import android.view.View;
public final class iq9 implements Runnable {
    public final byte a;
    public final mr9 b;
    public final wl0 c;

    public iq9(mr9 mr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = mr9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        wl0 wl0Var = this.c;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                mr9Var.g3(wl0Var);
                return;
            case 1:
                View J1 = mr9Var.J1(wl0Var);
                if (J1 instanceof jv9) {
                    jv9 jv9Var = (jv9) J1;
                    jv9Var.A();
                    jv9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                mr9Var.g3(wl0Var);
                return;
            case 3:
                mr9Var.f3(wl0Var, true);
                return;
            case 4:
                mr9Var.f3(wl0Var, false);
                return;
            case 5:
                mr9Var.f3(wl0Var, true);
                return;
            case 6:
                mr9Var.g3(wl0Var);
                return;
            case 7:
                mr9Var.e3(wl0Var, false);
                return;
            case 8:
                mr9Var.e3(wl0Var, true);
                return;
            case 9:
                mr9Var.e3(wl0Var, true);
                return;
            case 10:
                mr9Var.g3(wl0Var);
                return;
            case 11:
                mr9Var.f3(wl0Var, false);
                return;
            case 12:
                mr9Var.e3(wl0Var, true);
                return;
            case 13:
                View J12 = mr9Var.J1(wl0Var);
                if (J12 instanceof iwb) {
                    mr9Var.w3.a0(0, 0, (iwb) J12);
                    return;
                }
                return;
            case 14:
                View J13 = mr9Var.J1(wl0Var);
                if (J13 instanceof iwb) {
                    if (J13 instanceof jv9) {
                        i = ((jv9) J13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    mr9Var.w3.a0(0, i, (iwb) J13);
                    return;
                }
                return;
            case 15:
                mr9Var.i3(wl0Var);
                return;
            case 16:
                mr9Var.g3(wl0Var);
                return;
            case 17:
                View J14 = mr9Var.J1(wl0Var);
                if (J14 instanceof jv9) {
                    jv9 jv9Var2 = (jv9) J14;
                    jv9Var2.A();
                    jv9Var2.getEditText().setSelection(jv9Var2.getEditText().length());
                    return;
                } else if (J14 instanceof wu9) {
                    wu9 wu9Var = (wu9) J14;
                    if (wu9Var.getGrid().getChildCount() > 0) {
                        View childAt = wu9Var.getGrid().getChildAt(0);
                        if (childAt instanceof zu9) {
                            ((zu9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                mr9Var.h3(wl0Var);
                return;
            case 19:
                View J15 = mr9Var.J1(wl0Var);
                if (J15 instanceof oo9) {
                    ((oo9) J15).d.P();
                    return;
                }
                return;
            case 20:
                mr9Var.h3(wl0Var);
                return;
            case 21:
                View J16 = mr9Var.J1(wl0Var);
                if (J16 instanceof jv9) {
                    jv9 jv9Var3 = (jv9) J16;
                    jv9Var3.A();
                    jv9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                mr9Var.k5(wl0Var, "");
                return;
            case 23:
                mr9Var.h3(wl0Var);
                return;
            case 24:
                View J17 = mr9Var.J1(wl0Var);
                if (J17 instanceof jv9) {
                    jv9 jv9Var4 = (jv9) J17;
                    jv9Var4.A();
                    jv9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                mr9Var.g3(wl0Var);
                return;
            case 26:
                mr9Var.g3(wl0Var);
                return;
            case 27:
                mr9Var.g3(wl0Var);
                return;
            case 28:
                mr9Var.g3(wl0Var);
                return;
            default:
                mr9Var.g3(wl0Var);
                return;
        }
    }
}
