package defpackage;

import android.view.View;
public final class dp9 implements Runnable {
    public final byte a;
    public final jq9 b;
    public final vl0 c;

    public dp9(jq9 jq9Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = jq9Var;
        this.c = vl0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        vl0 vl0Var = this.c;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                jq9Var.g3(vl0Var);
                return;
            case 1:
                View J1 = jq9Var.J1(vl0Var);
                if (J1 instanceof fu9) {
                    fu9 fu9Var = (fu9) J1;
                    fu9Var.A();
                    fu9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                jq9Var.g3(vl0Var);
                return;
            case 3:
                jq9Var.f3(vl0Var, true);
                return;
            case 4:
                jq9Var.f3(vl0Var, false);
                return;
            case 5:
                jq9Var.f3(vl0Var, true);
                return;
            case 6:
                jq9Var.g3(vl0Var);
                return;
            case 7:
                jq9Var.e3(vl0Var, false);
                return;
            case 8:
                jq9Var.e3(vl0Var, true);
                return;
            case 9:
                jq9Var.e3(vl0Var, true);
                return;
            case 10:
                jq9Var.g3(vl0Var);
                return;
            case 11:
                jq9Var.f3(vl0Var, false);
                return;
            case 12:
                jq9Var.e3(vl0Var, true);
                return;
            case 13:
                View J12 = jq9Var.J1(vl0Var);
                if (J12 instanceof oub) {
                    jq9Var.w3.a0(0, 0, (oub) J12);
                    return;
                }
                return;
            case 14:
                View J13 = jq9Var.J1(vl0Var);
                if (J13 instanceof oub) {
                    if (J13 instanceof fu9) {
                        i = ((fu9) J13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    jq9Var.w3.a0(0, i, (oub) J13);
                    return;
                }
                return;
            case 15:
                jq9Var.i3(vl0Var);
                return;
            case 16:
                jq9Var.g3(vl0Var);
                return;
            case 17:
                View J14 = jq9Var.J1(vl0Var);
                if (J14 instanceof fu9) {
                    fu9 fu9Var2 = (fu9) J14;
                    fu9Var2.A();
                    fu9Var2.getEditText().setSelection(fu9Var2.getEditText().length());
                    return;
                } else if (J14 instanceof rt9) {
                    rt9 rt9Var = (rt9) J14;
                    if (rt9Var.getGrid().getChildCount() > 0) {
                        View childAt = rt9Var.getGrid().getChildAt(0);
                        if (childAt instanceof ut9) {
                            ((ut9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                jq9Var.h3(vl0Var);
                return;
            case 19:
                View J15 = jq9Var.J1(vl0Var);
                if (J15 instanceof mn9) {
                    ((mn9) J15).d.P();
                    return;
                }
                return;
            case 20:
                jq9Var.h3(vl0Var);
                return;
            case 21:
                View J16 = jq9Var.J1(vl0Var);
                if (J16 instanceof fu9) {
                    fu9 fu9Var3 = (fu9) J16;
                    fu9Var3.A();
                    fu9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                jq9Var.k5(vl0Var, "");
                return;
            case 23:
                jq9Var.h3(vl0Var);
                return;
            case 24:
                View J17 = jq9Var.J1(vl0Var);
                if (J17 instanceof fu9) {
                    fu9 fu9Var4 = (fu9) J17;
                    fu9Var4.A();
                    fu9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                jq9Var.g3(vl0Var);
                return;
            case 26:
                jq9Var.g3(vl0Var);
                return;
            case 27:
                jq9Var.g3(vl0Var);
                return;
            case 28:
                jq9Var.g3(vl0Var);
                return;
            default:
                jq9Var.g3(vl0Var);
                return;
        }
    }
}
