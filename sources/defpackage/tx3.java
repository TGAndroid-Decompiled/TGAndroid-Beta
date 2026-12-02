package defpackage;

import android.view.View;
public final class tx3 implements Runnable {
    public final int a;
    public final int b;
    public final wx3 c;

    public tx3(wx3 wx3Var, int i, int i2) {
        this.c = wx3Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        ld2 ld2Var;
        bw1 bw1Var;
        wx3 wx3Var = this.c;
        wr1 wr1Var = wx3Var.I;
        if (wx3Var.n) {
            int i = 0;
            while (true) {
                if (i < wr1Var.getChildCount()) {
                    View childAt = wr1Var.getChildAt(i);
                    if (childAt instanceof ld2) {
                        ld2Var = (ld2) childAt;
                        String V1 = ld2Var.getMessageObject().V1();
                        if (V1 == null) {
                            V1 = ld2Var.getMessageObject().k.message;
                        }
                        if (ld2Var.getPhotoImage().E() && V1 != null && ld2Var.getMessageObject().e1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    ld2Var = null;
                    break;
                }
            }
            if (ld2Var != null && (bw1Var = wx3Var.a) != null) {
                bw1Var.ib(ld2Var);
                String V12 = ld2Var.getMessageObject().V1();
                if (!mz3.a(V12) && !"🍑".equals(V12) && !"⚰".equals(V12) && !ld2Var.getMessageObject().V3() && !ld2Var.getMessageObject().F2()) {
                    try {
                        ld2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                wx3Var.n(ld2Var, this.b, false, true);
            }
        }
    }
}
