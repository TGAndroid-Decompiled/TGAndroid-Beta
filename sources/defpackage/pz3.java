package defpackage;

import android.view.View;
public final class pz3 implements Runnable {
    public final int a;
    public final int b;
    public final sz3 c;

    public pz3(sz3 sz3Var, int i, int i2) {
        this.c = sz3Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        pd2 pd2Var;
        yv1 yv1Var;
        sz3 sz3Var = this.c;
        es1 es1Var = sz3Var.L;
        if (sz3Var.n) {
            int i = 0;
            while (true) {
                if (i < es1Var.getChildCount()) {
                    View childAt = es1Var.getChildAt(i);
                    if (childAt instanceof pd2) {
                        pd2Var = (pd2) childAt;
                        String d2 = pd2Var.getMessageObject().d2();
                        if (d2 == null) {
                            d2 = pd2Var.getMessageObject().k.message;
                        }
                        if (pd2Var.getPhotoImage().D() && d2 != null && pd2Var.getMessageObject().j1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    pd2Var = null;
                    break;
                }
            }
            if (pd2Var != null && (yv1Var = sz3Var.a) != null) {
                yv1Var.tb(pd2Var);
                String d22 = pd2Var.getMessageObject().d2();
                if (!g14.a(d22) && !"🍑".equals(d22) && !"⚰".equals(d22) && !pd2Var.getMessageObject().j4() && !pd2Var.getMessageObject().R2()) {
                    try {
                        pd2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                sz3Var.n(pd2Var, this.b, false, true);
            }
        }
    }
}
