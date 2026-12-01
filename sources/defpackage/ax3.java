package defpackage;

import android.view.View;
public final class ax3 implements Runnable {
    public final int a;
    public final int b;
    public final dx3 c;

    public ax3(dx3 dx3Var, int i, int i2) {
        this.c = dx3Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        yc2 yc2Var;
        ov1 ov1Var;
        dx3 dx3Var = this.c;
        jr1 jr1Var = dx3Var.I;
        if (dx3Var.n) {
            int i = 0;
            while (true) {
                if (i < jr1Var.getChildCount()) {
                    View childAt = jr1Var.getChildAt(i);
                    if (childAt instanceof yc2) {
                        yc2Var = (yc2) childAt;
                        String V1 = yc2Var.getMessageObject().V1();
                        if (V1 == null) {
                            V1 = yc2Var.getMessageObject().k.message;
                        }
                        if (yc2Var.getPhotoImage().E() && V1 != null && yc2Var.getMessageObject().e1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    yc2Var = null;
                    break;
                }
            }
            if (yc2Var != null && (ov1Var = dx3Var.a) != null) {
                ov1Var.ib(yc2Var);
                String V12 = yc2Var.getMessageObject().V1();
                if (!sy3.a(V12) && !"🍑".equals(V12) && !"⚰".equals(V12) && !yc2Var.getMessageObject().V3() && !yc2Var.getMessageObject().F2()) {
                    try {
                        yc2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                dx3Var.n(yc2Var, this.b, false, true);
            }
        }
    }
}
