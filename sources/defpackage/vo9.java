package defpackage;

import android.view.View;
public final class vo9 implements Runnable {
    public final byte a;
    public final cq9 b;
    public final wl0 c;

    public vo9(cq9 cq9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = cq9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        wl0 wl0Var = this.c;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                cq9Var.g3(wl0Var);
                return;
            case 1:
                View J1 = cq9Var.J1(wl0Var);
                if (J1 instanceof xt9) {
                    xt9 xt9Var = (xt9) J1;
                    xt9Var.A();
                    xt9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                cq9Var.g3(wl0Var);
                return;
            case 3:
                cq9Var.f3(wl0Var, true);
                return;
            case 4:
                cq9Var.f3(wl0Var, false);
                return;
            case 5:
                cq9Var.f3(wl0Var, true);
                return;
            case 6:
                cq9Var.g3(wl0Var);
                return;
            case 7:
                cq9Var.e3(wl0Var, false);
                return;
            case 8:
                cq9Var.e3(wl0Var, true);
                return;
            case 9:
                cq9Var.e3(wl0Var, true);
                return;
            case 10:
                cq9Var.g3(wl0Var);
                return;
            case 11:
                cq9Var.f3(wl0Var, false);
                return;
            case 12:
                cq9Var.e3(wl0Var, true);
                return;
            case 13:
                View J12 = cq9Var.J1(wl0Var);
                if (J12 instanceof kub) {
                    cq9Var.w3.a0(0, 0, (kub) J12);
                    return;
                }
                return;
            case 14:
                View J13 = cq9Var.J1(wl0Var);
                if (J13 instanceof kub) {
                    if (J13 instanceof xt9) {
                        i = ((xt9) J13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    cq9Var.w3.a0(0, i, (kub) J13);
                    return;
                }
                return;
            case 15:
                cq9Var.i3(wl0Var);
                return;
            case 16:
                cq9Var.g3(wl0Var);
                return;
            case 17:
                View J14 = cq9Var.J1(wl0Var);
                if (J14 instanceof xt9) {
                    xt9 xt9Var2 = (xt9) J14;
                    xt9Var2.A();
                    xt9Var2.getEditText().setSelection(xt9Var2.getEditText().length());
                    return;
                } else if (J14 instanceof kt9) {
                    kt9 kt9Var = (kt9) J14;
                    if (kt9Var.getGrid().getChildCount() > 0) {
                        View childAt = kt9Var.getGrid().getChildAt(0);
                        if (childAt instanceof nt9) {
                            ((nt9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                cq9Var.h3(wl0Var);
                return;
            case 19:
                View J15 = cq9Var.J1(wl0Var);
                if (J15 instanceof dn9) {
                    ((dn9) J15).d.P();
                    return;
                }
                return;
            case 20:
                cq9Var.h3(wl0Var);
                return;
            case 21:
                View J16 = cq9Var.J1(wl0Var);
                if (J16 instanceof xt9) {
                    xt9 xt9Var3 = (xt9) J16;
                    xt9Var3.A();
                    xt9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                cq9Var.k5(wl0Var, "");
                return;
            case 23:
                cq9Var.h3(wl0Var);
                return;
            case 24:
                View J17 = cq9Var.J1(wl0Var);
                if (J17 instanceof xt9) {
                    xt9 xt9Var4 = (xt9) J17;
                    xt9Var4.A();
                    xt9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                cq9Var.g3(wl0Var);
                return;
            case 26:
                cq9Var.g3(wl0Var);
                return;
            case 27:
                cq9Var.g3(wl0Var);
                return;
            case 28:
                cq9Var.g3(wl0Var);
                return;
            default:
                cq9Var.g3(wl0Var);
                return;
        }
    }
}
