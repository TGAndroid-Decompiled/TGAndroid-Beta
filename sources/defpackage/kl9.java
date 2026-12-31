package defpackage;

import android.view.View;
public final class kl9 implements Runnable {
    public final byte a;
    public final om9 b;
    public final hm0 c;

    public kl9(om9 om9Var, hm0 hm0Var, byte b) {
        this.a = b;
        this.b = om9Var;
        this.c = hm0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        hm0 hm0Var = this.c;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                om9Var.i3(hm0Var);
                return;
            case 1:
                om9Var.i3(hm0Var);
                return;
            case 2:
                om9Var.h3(hm0Var, true);
                return;
            case 3:
                om9Var.h3(hm0Var, false);
                return;
            case 4:
                om9Var.h3(hm0Var, true);
                return;
            case 5:
                om9Var.i3(hm0Var);
                return;
            case 6:
                om9Var.g3(hm0Var, false);
                return;
            case 7:
                om9Var.g3(hm0Var, true);
                return;
            case 8:
                om9Var.g3(hm0Var, true);
                return;
            case 9:
                om9Var.i3(hm0Var);
                return;
            case 10:
                om9Var.h3(hm0Var, false);
                return;
            case 11:
                om9Var.g3(hm0Var, true);
                return;
            case 12:
                View L1 = om9Var.L1(hm0Var);
                if (L1 instanceof cq9) {
                    cq9 cq9Var = (cq9) L1;
                    cq9Var.A();
                    cq9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 13:
                View L12 = om9Var.L1(hm0Var);
                if (L12 instanceof zse) {
                    om9Var.y3.a0(0, 0, (zse) L12);
                    return;
                }
                return;
            case 14:
                View L13 = om9Var.L1(hm0Var);
                if (L13 instanceof zse) {
                    if (L13 instanceof cq9) {
                        i = ((cq9) L13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    om9Var.y3.a0(0, i, (zse) L13);
                    return;
                }
                return;
            case 15:
                om9Var.k3(hm0Var);
                return;
            case 16:
                om9Var.i3(hm0Var);
                return;
            case 17:
                om9Var.j3(hm0Var);
                return;
            case 18:
                View L14 = om9Var.L1(hm0Var);
                if (L14 instanceof vj9) {
                    ((vj9) L14).d.P();
                    return;
                }
                return;
            case 19:
                om9Var.j3(hm0Var);
                return;
            case 20:
                View L15 = om9Var.L1(hm0Var);
                if (L15 instanceof cq9) {
                    cq9 cq9Var2 = (cq9) L15;
                    cq9Var2.A();
                    cq9Var2.getEditText().setSelection(cq9Var2.getEditText().length());
                    return;
                } else if (L15 instanceof tp9) {
                    tp9 tp9Var = (tp9) L15;
                    if (tp9Var.getGrid().getChildCount() > 0) {
                        View childAt = tp9Var.getGrid().getChildAt(0);
                        if (childAt instanceof wp9) {
                            ((wp9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 21:
                View L16 = om9Var.L1(hm0Var);
                if (L16 instanceof cq9) {
                    cq9 cq9Var3 = (cq9) L16;
                    cq9Var3.A();
                    cq9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                om9Var.m5(hm0Var, "");
                return;
            case 23:
                om9Var.j3(hm0Var);
                return;
            case 24:
                View L17 = om9Var.L1(hm0Var);
                if (L17 instanceof cq9) {
                    cq9 cq9Var4 = (cq9) L17;
                    cq9Var4.A();
                    cq9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                om9Var.i3(hm0Var);
                return;
            case 26:
                om9Var.i3(hm0Var);
                return;
            case 27:
                om9Var.i3(hm0Var);
                return;
            case 28:
                om9Var.i3(hm0Var);
                return;
            default:
                om9Var.i3(hm0Var);
                return;
        }
    }
}
