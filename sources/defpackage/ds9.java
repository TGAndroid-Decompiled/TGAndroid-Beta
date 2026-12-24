package defpackage;

import android.view.View;
public final class ds9 implements Runnable {
    public final byte a;
    public final ht9 b;
    public final vl0 c;

    public ds9(ht9 ht9Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = vl0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        vl0 vl0Var = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                ht9Var.h3(vl0Var);
                return;
            case 1:
                View K1 = ht9Var.K1(vl0Var);
                if (K1 instanceof dx9) {
                    dx9 dx9Var = (dx9) K1;
                    dx9Var.A();
                    dx9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                ht9Var.h3(vl0Var);
                return;
            case 3:
                ht9Var.g3(vl0Var, true);
                return;
            case 4:
                ht9Var.g3(vl0Var, false);
                return;
            case 5:
                ht9Var.g3(vl0Var, true);
                return;
            case 6:
                ht9Var.h3(vl0Var);
                return;
            case 7:
                ht9Var.f3(vl0Var, false);
                return;
            case 8:
                ht9Var.f3(vl0Var, true);
                return;
            case 9:
                ht9Var.f3(vl0Var, true);
                return;
            case 10:
                ht9Var.h3(vl0Var);
                return;
            case 11:
                ht9Var.g3(vl0Var, false);
                return;
            case 12:
                ht9Var.f3(vl0Var, true);
                return;
            case 13:
                View K12 = ht9Var.K1(vl0Var);
                if (K12 instanceof pyb) {
                    ht9Var.v3.a0(0, 0, (pyb) K12);
                    return;
                }
                return;
            case 14:
                View K13 = ht9Var.K1(vl0Var);
                if (K13 instanceof pyb) {
                    if (K13 instanceof dx9) {
                        i = ((dx9) K13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    ht9Var.v3.a0(0, i, (pyb) K13);
                    return;
                }
                return;
            case 15:
                ht9Var.j3(vl0Var);
                return;
            case 16:
                ht9Var.h3(vl0Var);
                return;
            case 17:
                View K14 = ht9Var.K1(vl0Var);
                if (K14 instanceof dx9) {
                    dx9 dx9Var2 = (dx9) K14;
                    dx9Var2.A();
                    dx9Var2.getEditText().setSelection(dx9Var2.getEditText().length());
                    return;
                } else if (K14 instanceof qw9) {
                    qw9 qw9Var = (qw9) K14;
                    if (qw9Var.getGrid().getChildCount() > 0) {
                        View childAt = qw9Var.getGrid().getChildAt(0);
                        if (childAt instanceof tw9) {
                            ((tw9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                ht9Var.i3(vl0Var);
                return;
            case 19:
                View K15 = ht9Var.K1(vl0Var);
                if (K15 instanceof jq9) {
                    ((jq9) K15).d.P();
                    return;
                }
                return;
            case 20:
                ht9Var.i3(vl0Var);
                return;
            case 21:
                View K16 = ht9Var.K1(vl0Var);
                if (K16 instanceof dx9) {
                    dx9 dx9Var3 = (dx9) K16;
                    dx9Var3.A();
                    dx9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                ht9Var.l5(vl0Var, "");
                return;
            case 23:
                ht9Var.i3(vl0Var);
                return;
            case 24:
                View K17 = ht9Var.K1(vl0Var);
                if (K17 instanceof dx9) {
                    dx9 dx9Var4 = (dx9) K17;
                    dx9Var4.A();
                    dx9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                ht9Var.h3(vl0Var);
                return;
            case 26:
                ht9Var.h3(vl0Var);
                return;
            case 27:
                ht9Var.h3(vl0Var);
                return;
            case 28:
                ht9Var.h3(vl0Var);
                return;
            default:
                ht9Var.h3(vl0Var);
                return;
        }
    }
}
