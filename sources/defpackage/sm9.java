package defpackage;

import android.view.View;
public final class sm9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final kl0 c;

    public sm9(xn9 xn9Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = kl0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        kl0 kl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.g3(kl0Var);
                return;
            case 1:
                View J1 = xn9Var.J1(kl0Var);
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                xn9Var.g3(kl0Var);
                return;
            case 3:
                xn9Var.f3(kl0Var, true);
                return;
            case 4:
                xn9Var.f3(kl0Var, false);
                return;
            case 5:
                xn9Var.f3(kl0Var, true);
                return;
            case 6:
                xn9Var.g3(kl0Var);
                return;
            case 7:
                xn9Var.e3(kl0Var, false);
                return;
            case 8:
                xn9Var.e3(kl0Var, true);
                return;
            case 9:
                xn9Var.e3(kl0Var, true);
                return;
            case 10:
                xn9Var.g3(kl0Var);
                return;
            case 11:
                xn9Var.f3(kl0Var, false);
                return;
            case 12:
                xn9Var.e3(kl0Var, true);
                return;
            case 13:
                View J12 = xn9Var.J1(kl0Var);
                if (J12 instanceof yrb) {
                    xn9Var.v3.a0(0, 0, (yrb) J12);
                    return;
                }
                return;
            case 14:
                View J13 = xn9Var.J1(kl0Var);
                if (J13 instanceof yrb) {
                    if (J13 instanceof ur9) {
                        i = ((ur9) J13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    xn9Var.v3.a0(0, i, (yrb) J13);
                    return;
                }
                return;
            case 15:
                xn9Var.i3(kl0Var);
                return;
            case 16:
                xn9Var.g3(kl0Var);
                return;
            case 17:
                View J14 = xn9Var.J1(kl0Var);
                if (J14 instanceof ur9) {
                    ur9 ur9Var2 = (ur9) J14;
                    ur9Var2.A();
                    ur9Var2.getEditText().setSelection(ur9Var2.getEditText().length());
                    return;
                } else if (J14 instanceof hr9) {
                    hr9 hr9Var = (hr9) J14;
                    if (hr9Var.getGrid().getChildCount() > 0) {
                        View childAt = hr9Var.getGrid().getChildAt(0);
                        if (childAt instanceof kr9) {
                            ((kr9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                xn9Var.h3(kl0Var);
                return;
            case 19:
                View J15 = xn9Var.J1(kl0Var);
                if (J15 instanceof bl9) {
                    ((bl9) J15).d.P();
                    return;
                }
                return;
            case 20:
                xn9Var.h3(kl0Var);
                return;
            case 21:
                View J16 = xn9Var.J1(kl0Var);
                if (J16 instanceof ur9) {
                    ur9 ur9Var3 = (ur9) J16;
                    ur9Var3.A();
                    ur9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                xn9Var.k5(kl0Var, "");
                return;
            case 23:
                xn9Var.h3(kl0Var);
                return;
            case 24:
                View J17 = xn9Var.J1(kl0Var);
                if (J17 instanceof ur9) {
                    ur9 ur9Var4 = (ur9) J17;
                    ur9Var4.A();
                    ur9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                xn9Var.g3(kl0Var);
                return;
            case 26:
                xn9Var.g3(kl0Var);
                return;
            case 27:
                xn9Var.g3(kl0Var);
                return;
            case 28:
                xn9Var.g3(kl0Var);
                return;
            default:
                xn9Var.g3(kl0Var);
                return;
        }
    }
}
