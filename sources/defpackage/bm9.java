package defpackage;

import android.view.View;
public final class bm9 implements Runnable {
    public final byte a;
    public final hn9 b;
    public final xk0 c;

    public bm9(hn9 hn9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = xk0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        xk0 xk0Var = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                hn9Var.f3(xk0Var);
                return;
            case 1:
                View I1 = hn9Var.I1(xk0Var);
                if (I1 instanceof dr9) {
                    dr9 dr9Var = (dr9) I1;
                    dr9Var.A();
                    dr9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                hn9Var.f3(xk0Var);
                return;
            case 3:
                hn9Var.e3(xk0Var, true);
                return;
            case 4:
                hn9Var.e3(xk0Var, false);
                return;
            case 5:
                hn9Var.e3(xk0Var, true);
                return;
            case 6:
                hn9Var.f3(xk0Var);
                return;
            case 7:
                hn9Var.d3(xk0Var, false);
                return;
            case 8:
                hn9Var.d3(xk0Var, true);
                return;
            case 9:
                hn9Var.d3(xk0Var, true);
                return;
            case 10:
                hn9Var.f3(xk0Var);
                return;
            case 11:
                hn9Var.e3(xk0Var, false);
                return;
            case 12:
                hn9Var.d3(xk0Var, true);
                return;
            case 13:
                View I12 = hn9Var.I1(xk0Var);
                if (I12 instanceof drb) {
                    hn9Var.v3.a0(0, 0, (drb) I12);
                    return;
                }
                return;
            case 14:
                View I13 = hn9Var.I1(xk0Var);
                if (I13 instanceof drb) {
                    if (I13 instanceof dr9) {
                        i = ((dr9) I13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    hn9Var.v3.a0(0, i, (drb) I13);
                    return;
                }
                return;
            case 15:
                hn9Var.h3(xk0Var);
                return;
            case 16:
                hn9Var.f3(xk0Var);
                return;
            case 17:
                View I14 = hn9Var.I1(xk0Var);
                if (I14 instanceof dr9) {
                    dr9 dr9Var2 = (dr9) I14;
                    dr9Var2.A();
                    dr9Var2.getEditText().setSelection(dr9Var2.getEditText().length());
                    return;
                } else if (I14 instanceof qq9) {
                    qq9 qq9Var = (qq9) I14;
                    if (qq9Var.getGrid().getChildCount() > 0) {
                        View childAt = qq9Var.getGrid().getChildAt(0);
                        if (childAt instanceof tq9) {
                            ((tq9) childAt).a.O();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                hn9Var.g3(xk0Var);
                return;
            case 19:
                View I15 = hn9Var.I1(xk0Var);
                if (I15 instanceof kk9) {
                    ((kk9) I15).d.O();
                    return;
                }
                return;
            case 20:
                hn9Var.g3(xk0Var);
                return;
            case 21:
                View I16 = hn9Var.I1(xk0Var);
                if (I16 instanceof dr9) {
                    dr9 dr9Var3 = (dr9) I16;
                    dr9Var3.A();
                    dr9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                hn9Var.j5(xk0Var, "");
                return;
            case 23:
                hn9Var.g3(xk0Var);
                return;
            case 24:
                View I17 = hn9Var.I1(xk0Var);
                if (I17 instanceof dr9) {
                    dr9 dr9Var4 = (dr9) I17;
                    dr9Var4.A();
                    dr9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                hn9Var.f3(xk0Var);
                return;
            case 26:
                hn9Var.f3(xk0Var);
                return;
            case 27:
                hn9Var.f3(xk0Var);
                return;
            case 28:
                hn9Var.f3(xk0Var);
                return;
            default:
                hn9Var.f3(xk0Var);
                return;
        }
    }
}
