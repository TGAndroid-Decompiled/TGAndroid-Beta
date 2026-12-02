package defpackage;

import android.view.View;
public final class sm9 implements Runnable {
    public final byte a;
    public final yn9 b;
    public final jl0 c;

    public sm9(yn9 yn9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = jl0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        jl0 jl0Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.g3(jl0Var);
                return;
            case 1:
                View J1 = yn9Var.J1(jl0Var);
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                yn9Var.g3(jl0Var);
                return;
            case 3:
                yn9Var.f3(jl0Var, true);
                return;
            case 4:
                yn9Var.f3(jl0Var, false);
                return;
            case 5:
                yn9Var.f3(jl0Var, true);
                return;
            case 6:
                yn9Var.g3(jl0Var);
                return;
            case 7:
                yn9Var.e3(jl0Var, false);
                return;
            case 8:
                yn9Var.e3(jl0Var, true);
                return;
            case 9:
                yn9Var.e3(jl0Var, true);
                return;
            case 10:
                yn9Var.g3(jl0Var);
                return;
            case 11:
                yn9Var.f3(jl0Var, false);
                return;
            case 12:
                yn9Var.e3(jl0Var, true);
                return;
            case 13:
                View J12 = yn9Var.J1(jl0Var);
                if (J12 instanceof yrb) {
                    yn9Var.v3.a0(0, 0, (yrb) J12);
                    return;
                }
                return;
            case 14:
                View J13 = yn9Var.J1(jl0Var);
                if (J13 instanceof yrb) {
                    if (J13 instanceof ur9) {
                        i = ((ur9) J13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    yn9Var.v3.a0(0, i, (yrb) J13);
                    return;
                }
                return;
            case 15:
                yn9Var.i3(jl0Var);
                return;
            case 16:
                yn9Var.g3(jl0Var);
                return;
            case 17:
                View J14 = yn9Var.J1(jl0Var);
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
                yn9Var.h3(jl0Var);
                return;
            case 19:
                View J15 = yn9Var.J1(jl0Var);
                if (J15 instanceof bl9) {
                    ((bl9) J15).d.P();
                    return;
                }
                return;
            case 20:
                yn9Var.h3(jl0Var);
                return;
            case 21:
                View J16 = yn9Var.J1(jl0Var);
                if (J16 instanceof ur9) {
                    ur9 ur9Var3 = (ur9) J16;
                    ur9Var3.A();
                    ur9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                yn9Var.k5(jl0Var, "");
                return;
            case 23:
                yn9Var.h3(jl0Var);
                return;
            case 24:
                View J17 = yn9Var.J1(jl0Var);
                if (J17 instanceof ur9) {
                    ur9 ur9Var4 = (ur9) J17;
                    ur9Var4.A();
                    ur9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                yn9Var.g3(jl0Var);
                return;
            case 26:
                yn9Var.g3(jl0Var);
                return;
            case 27:
                yn9Var.g3(jl0Var);
                return;
            case 28:
                yn9Var.g3(jl0Var);
                return;
            default:
                yn9Var.g3(jl0Var);
                return;
        }
    }
}
