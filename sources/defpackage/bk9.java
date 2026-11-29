package defpackage;

import android.view.View;
public final class bk9 implements Runnable {
    public final byte a;
    public final hl9 b;
    public final ml0 c;

    public bk9(hl9 hl9Var, ml0 ml0Var, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = ml0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ml0 ml0Var = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                hl9Var.b3(ml0Var);
                return;
            case 1:
                View E1 = hl9Var.E1(ml0Var);
                if (E1 instanceof cp9) {
                    cp9 cp9Var = (cp9) E1;
                    cp9Var.A();
                    cp9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                hl9Var.b3(ml0Var);
                return;
            case 3:
                hl9Var.a3(ml0Var, true);
                return;
            case 4:
                hl9Var.a3(ml0Var, false);
                return;
            case 5:
                hl9Var.a3(ml0Var, true);
                return;
            case 6:
                hl9Var.b3(ml0Var);
                return;
            case 7:
                hl9Var.Z2(ml0Var, false);
                return;
            case 8:
                hl9Var.Z2(ml0Var, true);
                return;
            case 9:
                hl9Var.Z2(ml0Var, true);
                return;
            case 10:
                hl9Var.b3(ml0Var);
                return;
            case 11:
                hl9Var.a3(ml0Var, false);
                return;
            case 12:
                hl9Var.Z2(ml0Var, true);
                return;
            case 13:
                View E12 = hl9Var.E1(ml0Var);
                if (E12 instanceof bpb) {
                    hl9Var.v3.a0(0, 0, (bpb) E12);
                    return;
                }
                return;
            case 14:
                View E13 = hl9Var.E1(ml0Var);
                if (E13 instanceof bpb) {
                    if (E13 instanceof cp9) {
                        i = ((cp9) E13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    hl9Var.v3.a0(0, i, (bpb) E13);
                    return;
                }
                return;
            case 15:
                hl9Var.d3(ml0Var);
                return;
            case 16:
                hl9Var.b3(ml0Var);
                return;
            case 17:
                View E14 = hl9Var.E1(ml0Var);
                if (E14 instanceof cp9) {
                    cp9 cp9Var2 = (cp9) E14;
                    cp9Var2.A();
                    cp9Var2.getEditText().setSelection(cp9Var2.getEditText().length());
                    return;
                } else if (E14 instanceof po9) {
                    po9 po9Var = (po9) E14;
                    if (po9Var.getGrid().getChildCount() > 0) {
                        View childAt = po9Var.getGrid().getChildAt(0);
                        if (childAt instanceof so9) {
                            ((so9) childAt).a.O();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                hl9Var.c3(ml0Var);
                return;
            case 19:
                View E15 = hl9Var.E1(ml0Var);
                if (E15 instanceof ji9) {
                    ((ji9) E15).d.O();
                    return;
                }
                return;
            case 20:
                hl9Var.c3(ml0Var);
                return;
            case 21:
                View E16 = hl9Var.E1(ml0Var);
                if (E16 instanceof cp9) {
                    cp9 cp9Var3 = (cp9) E16;
                    cp9Var3.A();
                    cp9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                hl9Var.f5(ml0Var, "");
                return;
            case 23:
                hl9Var.c3(ml0Var);
                return;
            case 24:
                View E17 = hl9Var.E1(ml0Var);
                if (E17 instanceof cp9) {
                    cp9 cp9Var4 = (cp9) E17;
                    cp9Var4.A();
                    cp9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                hl9Var.b3(ml0Var);
                return;
            case 26:
                hl9Var.b3(ml0Var);
                return;
            case 27:
                hl9Var.b3(ml0Var);
                return;
            case 28:
                hl9Var.b3(ml0Var);
                return;
            default:
                hl9Var.b3(ml0Var);
                return;
        }
    }
}
