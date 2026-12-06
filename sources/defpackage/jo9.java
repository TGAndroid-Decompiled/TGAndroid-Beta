package defpackage;

import android.view.View;
public final class jo9 implements Runnable {
    public final byte a;
    public final op9 b;
    public final ql0 c;

    public jo9(op9 op9Var, ql0 ql0Var, byte b) {
        this.a = b;
        this.b = op9Var;
        this.c = ql0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ql0 ql0Var = this.c;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                op9Var.g3(ql0Var);
                return;
            case 1:
                View J1 = op9Var.J1(ql0Var);
                if (J1 instanceof kt9) {
                    kt9 kt9Var = (kt9) J1;
                    kt9Var.A();
                    kt9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                op9Var.g3(ql0Var);
                return;
            case 3:
                op9Var.f3(ql0Var, true);
                return;
            case 4:
                op9Var.f3(ql0Var, false);
                return;
            case 5:
                op9Var.f3(ql0Var, true);
                return;
            case 6:
                op9Var.g3(ql0Var);
                return;
            case 7:
                op9Var.e3(ql0Var, false);
                return;
            case 8:
                op9Var.e3(ql0Var, true);
                return;
            case 9:
                op9Var.e3(ql0Var, true);
                return;
            case 10:
                op9Var.g3(ql0Var);
                return;
            case 11:
                op9Var.f3(ql0Var, false);
                return;
            case 12:
                op9Var.e3(ql0Var, true);
                return;
            case 13:
                View J12 = op9Var.J1(ql0Var);
                if (J12 instanceof stb) {
                    op9Var.w3.a0(0, 0, (stb) J12);
                    return;
                }
                return;
            case 14:
                View J13 = op9Var.J1(ql0Var);
                if (J13 instanceof stb) {
                    if (J13 instanceof kt9) {
                        i = ((kt9) J13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    op9Var.w3.a0(0, i, (stb) J13);
                    return;
                }
                return;
            case 15:
                op9Var.i3(ql0Var);
                return;
            case 16:
                op9Var.g3(ql0Var);
                return;
            case 17:
                View J14 = op9Var.J1(ql0Var);
                if (J14 instanceof kt9) {
                    kt9 kt9Var2 = (kt9) J14;
                    kt9Var2.A();
                    kt9Var2.getEditText().setSelection(kt9Var2.getEditText().length());
                    return;
                } else if (J14 instanceof ws9) {
                    ws9 ws9Var = (ws9) J14;
                    if (ws9Var.getGrid().getChildCount() > 0) {
                        View childAt = ws9Var.getGrid().getChildAt(0);
                        if (childAt instanceof zs9) {
                            ((zs9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                op9Var.h3(ql0Var);
                return;
            case 19:
                View J15 = op9Var.J1(ql0Var);
                if (J15 instanceof sm9) {
                    ((sm9) J15).d.P();
                    return;
                }
                return;
            case 20:
                op9Var.h3(ql0Var);
                return;
            case 21:
                View J16 = op9Var.J1(ql0Var);
                if (J16 instanceof kt9) {
                    kt9 kt9Var3 = (kt9) J16;
                    kt9Var3.A();
                    kt9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                op9Var.k5(ql0Var, "");
                return;
            case 23:
                op9Var.h3(ql0Var);
                return;
            case 24:
                View J17 = op9Var.J1(ql0Var);
                if (J17 instanceof kt9) {
                    kt9 kt9Var4 = (kt9) J17;
                    kt9Var4.A();
                    kt9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                op9Var.g3(ql0Var);
                return;
            case 26:
                op9Var.g3(ql0Var);
                return;
            case 27:
                op9Var.g3(ql0Var);
                return;
            case 28:
                op9Var.g3(ql0Var);
                return;
            default:
                op9Var.g3(ql0Var);
                return;
        }
    }
}
