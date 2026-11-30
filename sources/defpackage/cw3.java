package defpackage;

import android.view.View;
public final class cw3 implements Runnable {
    public final int a;
    public final int b;
    public final fw3 c;

    public cw3(fw3 fw3Var, int i, int i2) {
        this.c = fw3Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        fc2 fc2Var;
        cv1 cv1Var;
        fw3 fw3Var = this.c;
        yq1 yq1Var = fw3Var.I;
        if (fw3Var.n) {
            int i = 0;
            while (true) {
                if (i < yq1Var.getChildCount()) {
                    View childAt = yq1Var.getChildAt(i);
                    if (childAt instanceof fc2) {
                        fc2Var = (fc2) childAt;
                        String V1 = fc2Var.getMessageObject().V1();
                        if (V1 == null) {
                            V1 = fc2Var.getMessageObject().k.message;
                        }
                        if (fc2Var.getPhotoImage().E() && V1 != null && fc2Var.getMessageObject().e1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    fc2Var = null;
                    break;
                }
            }
            if (fc2Var != null && (cv1Var = fw3Var.a) != null) {
                cv1Var.hb(fc2Var);
                String V12 = fc2Var.getMessageObject().V1();
                if (!vx3.a(V12) && !"🍑".equals(V12) && !"⚰".equals(V12) && !fc2Var.getMessageObject().V3() && !fc2Var.getMessageObject().F2()) {
                    try {
                        fc2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                fw3Var.n(fc2Var, this.b, false, true);
            }
        }
    }
}
