package defpackage;

import android.view.View;
public final class t24 implements Runnable {
    public final int a;
    public final int b;
    public final w24 c;

    public t24(w24 w24Var, int i, int i2) {
        this.c = w24Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        dg2 dg2Var;
        wx1 wx1Var;
        w24 w24Var = this.c;
        tt1 tt1Var = w24Var.L;
        if (w24Var.n) {
            int i = 0;
            while (true) {
                if (i < tt1Var.getChildCount()) {
                    View childAt = tt1Var.getChildAt(i);
                    if (childAt instanceof dg2) {
                        dg2Var = (dg2) childAt;
                        String c2 = dg2Var.getMessageObject().c2();
                        if (c2 == null) {
                            c2 = dg2Var.getMessageObject().k.message;
                        }
                        if (dg2Var.getPhotoImage().D() && c2 != null && dg2Var.getMessageObject().i1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    dg2Var = null;
                    break;
                }
            }
            if (dg2Var != null && (wx1Var = w24Var.a) != null) {
                wx1Var.qb(dg2Var);
                String c22 = dg2Var.getMessageObject().c2();
                if (!l44.a(c22) && !"🍑".equals(c22) && !"⚰".equals(c22) && !dg2Var.getMessageObject().h4() && !dg2Var.getMessageObject().P2()) {
                    try {
                        dg2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                w24Var.n(dg2Var, this.b, false, true);
            }
        }
    }
}
