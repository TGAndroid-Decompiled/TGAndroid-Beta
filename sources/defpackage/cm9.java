package defpackage;

import android.view.View;
public final class cm9 implements Runnable {
    public final byte a;
    public final in9 b;
    public final xk0 c;

    public cm9(in9 in9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = xk0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        xk0 xk0Var = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                in9Var.f3(xk0Var);
                return;
            case 1:
                View I1 = in9Var.I1(xk0Var);
                if (I1 instanceof er9) {
                    er9 er9Var = (er9) I1;
                    er9Var.A();
                    er9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                in9Var.f3(xk0Var);
                return;
            case 3:
                in9Var.e3(xk0Var, true);
                return;
            case 4:
                in9Var.e3(xk0Var, false);
                return;
            case 5:
                in9Var.e3(xk0Var, true);
                return;
            case 6:
                in9Var.f3(xk0Var);
                return;
            case 7:
                in9Var.d3(xk0Var, false);
                return;
            case 8:
                in9Var.d3(xk0Var, true);
                return;
            case 9:
                in9Var.d3(xk0Var, true);
                return;
            case 10:
                in9Var.f3(xk0Var);
                return;
            case 11:
                in9Var.e3(xk0Var, false);
                return;
            case 12:
                in9Var.d3(xk0Var, true);
                return;
            case 13:
                View I12 = in9Var.I1(xk0Var);
                if (I12 instanceof frb) {
                    in9Var.v3.a0(0, 0, (frb) I12);
                    return;
                }
                return;
            case 14:
                View I13 = in9Var.I1(xk0Var);
                if (I13 instanceof frb) {
                    if (I13 instanceof er9) {
                        i = ((er9) I13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    in9Var.v3.a0(0, i, (frb) I13);
                    return;
                }
                return;
            case 15:
                in9Var.h3(xk0Var);
                return;
            case 16:
                in9Var.f3(xk0Var);
                return;
            case 17:
                View I14 = in9Var.I1(xk0Var);
                if (I14 instanceof er9) {
                    er9 er9Var2 = (er9) I14;
                    er9Var2.A();
                    er9Var2.getEditText().setSelection(er9Var2.getEditText().length());
                    return;
                } else if (I14 instanceof rq9) {
                    rq9 rq9Var = (rq9) I14;
                    if (rq9Var.getGrid().getChildCount() > 0) {
                        View childAt = rq9Var.getGrid().getChildAt(0);
                        if (childAt instanceof uq9) {
                            ((uq9) childAt).a.O();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                in9Var.g3(xk0Var);
                return;
            case 19:
                View I15 = in9Var.I1(xk0Var);
                if (I15 instanceof lk9) {
                    ((lk9) I15).d.O();
                    return;
                }
                return;
            case 20:
                in9Var.g3(xk0Var);
                return;
            case 21:
                View I16 = in9Var.I1(xk0Var);
                if (I16 instanceof er9) {
                    er9 er9Var3 = (er9) I16;
                    er9Var3.A();
                    er9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                in9Var.j5(xk0Var, "");
                return;
            case 23:
                in9Var.g3(xk0Var);
                return;
            case 24:
                View I17 = in9Var.I1(xk0Var);
                if (I17 instanceof er9) {
                    er9 er9Var4 = (er9) I17;
                    er9Var4.A();
                    er9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                in9Var.f3(xk0Var);
                return;
            case 26:
                in9Var.f3(xk0Var);
                return;
            case 27:
                in9Var.f3(xk0Var);
                return;
            case 28:
                in9Var.f3(xk0Var);
                return;
            default:
                in9Var.f3(xk0Var);
                return;
        }
    }
}
