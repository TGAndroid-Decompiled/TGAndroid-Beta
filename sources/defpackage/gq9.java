package defpackage;

import android.view.View;
public final class gq9 implements Runnable {
    public final byte a;
    public final kr9 b;
    public final wl0 c;

    public gq9(kr9 kr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = kr9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        wl0 wl0Var = this.c;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                kr9Var.g3(wl0Var);
                return;
            case 1:
                View J1 = kr9Var.J1(wl0Var);
                if (J1 instanceof gv9) {
                    gv9 gv9Var = (gv9) J1;
                    gv9Var.A();
                    gv9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                kr9Var.g3(wl0Var);
                return;
            case 3:
                kr9Var.f3(wl0Var, true);
                return;
            case 4:
                kr9Var.f3(wl0Var, false);
                return;
            case 5:
                kr9Var.f3(wl0Var, true);
                return;
            case 6:
                kr9Var.g3(wl0Var);
                return;
            case 7:
                kr9Var.e3(wl0Var, false);
                return;
            case 8:
                kr9Var.e3(wl0Var, true);
                return;
            case 9:
                kr9Var.e3(wl0Var, true);
                return;
            case 10:
                kr9Var.g3(wl0Var);
                return;
            case 11:
                kr9Var.f3(wl0Var, false);
                return;
            case 12:
                kr9Var.e3(wl0Var, true);
                return;
            case 13:
                View J12 = kr9Var.J1(wl0Var);
                if (J12 instanceof gwb) {
                    kr9Var.w3.a0(0, 0, (gwb) J12);
                    return;
                }
                return;
            case 14:
                View J13 = kr9Var.J1(wl0Var);
                if (J13 instanceof gwb) {
                    if (J13 instanceof gv9) {
                        i = ((gv9) J13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    kr9Var.w3.a0(0, i, (gwb) J13);
                    return;
                }
                return;
            case 15:
                kr9Var.i3(wl0Var);
                return;
            case 16:
                kr9Var.g3(wl0Var);
                return;
            case 17:
                View J14 = kr9Var.J1(wl0Var);
                if (J14 instanceof gv9) {
                    gv9 gv9Var2 = (gv9) J14;
                    gv9Var2.A();
                    gv9Var2.getEditText().setSelection(gv9Var2.getEditText().length());
                    return;
                } else if (J14 instanceof tu9) {
                    tu9 tu9Var = (tu9) J14;
                    if (tu9Var.getGrid().getChildCount() > 0) {
                        View childAt = tu9Var.getGrid().getChildAt(0);
                        if (childAt instanceof wu9) {
                            ((wu9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                kr9Var.h3(wl0Var);
                return;
            case 19:
                View J15 = kr9Var.J1(wl0Var);
                if (J15 instanceof mo9) {
                    ((mo9) J15).d.P();
                    return;
                }
                return;
            case 20:
                kr9Var.h3(wl0Var);
                return;
            case 21:
                View J16 = kr9Var.J1(wl0Var);
                if (J16 instanceof gv9) {
                    gv9 gv9Var3 = (gv9) J16;
                    gv9Var3.A();
                    gv9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                kr9Var.k5(wl0Var, "");
                return;
            case 23:
                kr9Var.h3(wl0Var);
                return;
            case 24:
                View J17 = kr9Var.J1(wl0Var);
                if (J17 instanceof gv9) {
                    gv9 gv9Var4 = (gv9) J17;
                    gv9Var4.A();
                    gv9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                kr9Var.g3(wl0Var);
                return;
            case 26:
                kr9Var.g3(wl0Var);
                return;
            case 27:
                kr9Var.g3(wl0Var);
                return;
            case 28:
                kr9Var.g3(wl0Var);
                return;
            default:
                kr9Var.g3(wl0Var);
                return;
        }
    }
}
