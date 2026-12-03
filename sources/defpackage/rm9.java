package defpackage;

import android.view.View;
public final class rm9 implements Runnable {
    public final byte a;
    public final xn9 b;
    public final jl0 c;

    public rm9(xn9 xn9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = jl0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        jl0 jl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.g3(jl0Var);
                return;
            case 1:
                View J1 = xn9Var.J1(jl0Var);
                if (J1 instanceof tr9) {
                    tr9 tr9Var = (tr9) J1;
                    tr9Var.A();
                    tr9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                xn9Var.g3(jl0Var);
                return;
            case 3:
                xn9Var.f3(jl0Var, true);
                return;
            case 4:
                xn9Var.f3(jl0Var, false);
                return;
            case 5:
                xn9Var.f3(jl0Var, true);
                return;
            case 6:
                xn9Var.g3(jl0Var);
                return;
            case 7:
                xn9Var.e3(jl0Var, false);
                return;
            case 8:
                xn9Var.e3(jl0Var, true);
                return;
            case 9:
                xn9Var.e3(jl0Var, true);
                return;
            case 10:
                xn9Var.g3(jl0Var);
                return;
            case 11:
                xn9Var.f3(jl0Var, false);
                return;
            case 12:
                xn9Var.e3(jl0Var, true);
                return;
            case 13:
                View J12 = xn9Var.J1(jl0Var);
                if (J12 instanceof xrb) {
                    xn9Var.v3.a0(0, 0, (xrb) J12);
                    return;
                }
                return;
            case 14:
                View J13 = xn9Var.J1(jl0Var);
                if (J13 instanceof xrb) {
                    if (J13 instanceof tr9) {
                        i = ((tr9) J13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    xn9Var.v3.a0(0, i, (xrb) J13);
                    return;
                }
                return;
            case 15:
                xn9Var.i3(jl0Var);
                return;
            case 16:
                xn9Var.g3(jl0Var);
                return;
            case 17:
                View J14 = xn9Var.J1(jl0Var);
                if (J14 instanceof tr9) {
                    tr9 tr9Var2 = (tr9) J14;
                    tr9Var2.A();
                    tr9Var2.getEditText().setSelection(tr9Var2.getEditText().length());
                    return;
                } else if (J14 instanceof gr9) {
                    gr9 gr9Var = (gr9) J14;
                    if (gr9Var.getGrid().getChildCount() > 0) {
                        View childAt = gr9Var.getGrid().getChildAt(0);
                        if (childAt instanceof jr9) {
                            ((jr9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                xn9Var.h3(jl0Var);
                return;
            case 19:
                View J15 = xn9Var.J1(jl0Var);
                if (J15 instanceof al9) {
                    ((al9) J15).d.P();
                    return;
                }
                return;
            case 20:
                xn9Var.h3(jl0Var);
                return;
            case 21:
                View J16 = xn9Var.J1(jl0Var);
                if (J16 instanceof tr9) {
                    tr9 tr9Var3 = (tr9) J16;
                    tr9Var3.A();
                    tr9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                xn9Var.k5(jl0Var, "");
                return;
            case 23:
                xn9Var.h3(jl0Var);
                return;
            case 24:
                View J17 = xn9Var.J1(jl0Var);
                if (J17 instanceof tr9) {
                    tr9 tr9Var4 = (tr9) J17;
                    tr9Var4.A();
                    tr9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                xn9Var.g3(jl0Var);
                return;
            case 26:
                xn9Var.g3(jl0Var);
                return;
            case 27:
                xn9Var.g3(jl0Var);
                return;
            case 28:
                xn9Var.g3(jl0Var);
                return;
            default:
                xn9Var.g3(jl0Var);
                return;
        }
    }
}
