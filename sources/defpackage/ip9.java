package defpackage;

import android.view.View;
public final class ip9 implements Runnable {
    public final byte a;
    public final mq9 b;
    public final nm0 c;

    public ip9(mq9 mq9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = nm0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        nm0 nm0Var = this.c;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                mq9Var.i3(nm0Var);
                return;
            case 1:
                View L1 = mq9Var.L1(nm0Var);
                if (L1 instanceof hu9) {
                    hu9 hu9Var = (hu9) L1;
                    hu9Var.A();
                    hu9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                mq9Var.i3(nm0Var);
                return;
            case 3:
                mq9Var.h3(nm0Var, true);
                return;
            case 4:
                mq9Var.h3(nm0Var, false);
                return;
            case 5:
                mq9Var.h3(nm0Var, true);
                return;
            case 6:
                mq9Var.i3(nm0Var);
                return;
            case 7:
                mq9Var.g3(nm0Var, false);
                return;
            case 8:
                mq9Var.g3(nm0Var, true);
                return;
            case 9:
                mq9Var.g3(nm0Var, true);
                return;
            case 10:
                mq9Var.i3(nm0Var);
                return;
            case 11:
                mq9Var.h3(nm0Var, false);
                return;
            case 12:
                mq9Var.g3(nm0Var, true);
                return;
            case 13:
                View L12 = mq9Var.L1(nm0Var);
                if (L12 instanceof bhe) {
                    mq9Var.y3.a0(0, 0, (bhe) L12);
                    return;
                }
                return;
            case 14:
                View L13 = mq9Var.L1(nm0Var);
                if (L13 instanceof bhe) {
                    if (L13 instanceof hu9) {
                        i = ((hu9) L13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    mq9Var.y3.a0(0, i, (bhe) L13);
                    return;
                }
                return;
            case 15:
                mq9Var.k3(nm0Var);
                return;
            case 16:
                mq9Var.i3(nm0Var);
                return;
            case 17:
                View L14 = mq9Var.L1(nm0Var);
                if (L14 instanceof hu9) {
                    hu9 hu9Var2 = (hu9) L14;
                    hu9Var2.A();
                    hu9Var2.getEditText().setSelection(hu9Var2.getEditText().length());
                    return;
                } else if (L14 instanceof ut9) {
                    ut9 ut9Var = (ut9) L14;
                    if (ut9Var.getGrid().getChildCount() > 0) {
                        View childAt = ut9Var.getGrid().getChildAt(0);
                        if (childAt instanceof xt9) {
                            ((xt9) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                mq9Var.j3(nm0Var);
                return;
            case 19:
                View L15 = mq9Var.L1(nm0Var);
                if (L15 instanceof rn9) {
                    ((rn9) L15).d.P();
                    return;
                }
                return;
            case 20:
                mq9Var.j3(nm0Var);
                return;
            case 21:
                View L16 = mq9Var.L1(nm0Var);
                if (L16 instanceof hu9) {
                    hu9 hu9Var3 = (hu9) L16;
                    hu9Var3.A();
                    hu9Var3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                mq9Var.m5(nm0Var, "");
                return;
            case 23:
                mq9Var.j3(nm0Var);
                return;
            case 24:
                View L17 = mq9Var.L1(nm0Var);
                if (L17 instanceof hu9) {
                    hu9 hu9Var4 = (hu9) L17;
                    hu9Var4.A();
                    hu9Var4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                mq9Var.i3(nm0Var);
                return;
            case 26:
                mq9Var.i3(nm0Var);
                return;
            case 27:
                mq9Var.i3(nm0Var);
                return;
            case 28:
                mq9Var.i3(nm0Var);
                return;
            default:
                mq9Var.i3(nm0Var);
                return;
        }
    }
}
