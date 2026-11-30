package defpackage;

import android.view.View;
public final class rj9 implements Runnable {
    public final byte a;
    public final xk9 b;
    public final mk0 c;

    public rj9(xk9 xk9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = mk0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        mk0 mk0Var = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                xk9Var.c3(mk0Var);
                return;
            case 1:
                View F1 = xk9Var.F1(mk0Var);
                if (F1 instanceof so9) {
                    so9 so9Var = (so9) F1;
                    so9Var.A();
                    so9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                xk9Var.c3(mk0Var);
                return;
            case 3:
                xk9Var.b3(mk0Var, true);
                return;
            case 4:
                xk9Var.b3(mk0Var, false);
                return;
            case 5:
                xk9Var.b3(mk0Var, true);
                return;
            case 6:
                xk9Var.c3(mk0Var);
                return;
            case 7:
                xk9Var.a3(mk0Var, false);
                return;
            case 8:
                xk9Var.a3(mk0Var, true);
                return;
            case 9:
                xk9Var.a3(mk0Var, true);
                return;
            case 10:
                xk9Var.c3(mk0Var);
                return;
            case 11:
                xk9Var.b3(mk0Var, false);
                return;
            case 12:
                xk9Var.a3(mk0Var, true);
                return;
            case 13:
                View F12 = xk9Var.F1(mk0Var);
                if (F12 instanceof pob) {
                    xk9Var.v3.a0(0, 0, (pob) F12);
                    return;
                }
                return;
            case 14:
                View F13 = xk9Var.F1(mk0Var);
                if (F13 instanceof pob) {
                    if (F13 instanceof so9) {
                        i = ((so9) F13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    xk9Var.v3.a0(0, i, (pob) F13);
                    return;
                }
                return;
            case 15:
                xk9Var.e3(mk0Var);
                return;
            case 16:
                xk9Var.c3(mk0Var);
                return;
            case 17:
                View F14 = xk9Var.F1(mk0Var);
                if (F14 instanceof so9) {
                    so9 so9Var2 = (so9) F14;
                    so9Var2.A();
                    so9Var2.getEditText().setSelection(so9Var2.getEditText().length());
                    return;
                } else if (F14 instanceof fo9) {
                    fo9 fo9Var = (fo9) F14;
                    if (fo9Var.getGrid().getChildCount() > 0) {
                        View childAt = fo9Var.getGrid().getChildAt(0);
                        if (childAt instanceof io9) {
                            ((io9) childAt).a.O();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                xk9Var.d3(mk0Var);
                return;
            case 19:
                View F15 = xk9Var.F1(mk0Var);
                if (F15 instanceof ai9) {
                    ((ai9) F15).d.O();
                    return;
                }
                return;
            case 20:
                xk9Var.d3(mk0Var);
                return;
            case 21:
                View F16 = xk9Var.F1(mk0Var);
                if (F16 instanceof so9) {
                    so9 so9Var3 = (so9) F16;
                    so9Var3.A();
                    so9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                xk9Var.g5(mk0Var, "");
                return;
            case 23:
                xk9Var.d3(mk0Var);
                return;
            case 24:
                View F17 = xk9Var.F1(mk0Var);
                if (F17 instanceof so9) {
                    so9 so9Var4 = (so9) F17;
                    so9Var4.A();
                    so9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                xk9Var.c3(mk0Var);
                return;
            case 26:
                xk9Var.c3(mk0Var);
                return;
            case 27:
                xk9Var.c3(mk0Var);
                return;
            case 28:
                xk9Var.c3(mk0Var);
                return;
            default:
                xk9Var.c3(mk0Var);
                return;
        }
    }
}
