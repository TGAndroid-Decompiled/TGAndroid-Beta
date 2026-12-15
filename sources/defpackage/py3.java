package defpackage;

import android.view.View;
public final class py3 implements Runnable {
    public final int a;
    public final int b;
    public final sy3 c;

    public py3(sy3 sy3Var, int i, int i2) {
        this.c = sy3Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        yd2 yd2Var;
        gw1 gw1Var;
        sy3 sy3Var = this.c;
        es1 es1Var = sy3Var.I;
        if (sy3Var.n) {
            int i = 0;
            while (true) {
                if (i < es1Var.getChildCount()) {
                    View childAt = es1Var.getChildAt(i);
                    if (childAt instanceof yd2) {
                        yd2Var = (yd2) childAt;
                        String W1 = yd2Var.getMessageObject().W1();
                        if (W1 == null) {
                            W1 = yd2Var.getMessageObject().k.message;
                        }
                        if (yd2Var.getPhotoImage().E() && W1 != null && yd2Var.getMessageObject().f1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    yd2Var = null;
                    break;
                }
            }
            if (yd2Var != null && (gw1Var = sy3Var.a) != null) {
                gw1Var.fb(yd2Var);
                String W12 = yd2Var.getMessageObject().W1();
                if (!i04.a(W12) && !"🍑".equals(W12) && !"⚰".equals(W12) && !yd2Var.getMessageObject().X3() && !yd2Var.getMessageObject().H2()) {
                    try {
                        yd2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                sy3Var.n(yd2Var, this.b, false, true);
            }
        }
    }
}
