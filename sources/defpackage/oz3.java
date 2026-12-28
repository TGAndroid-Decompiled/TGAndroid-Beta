package defpackage;

import android.view.View;
public final class oz3 implements Runnable {
    public final int a;
    public final int b;
    public final rz3 c;

    public oz3(rz3 rz3Var, int i, int i2) {
        this.c = rz3Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        od2 od2Var;
        yv1 yv1Var;
        rz3 rz3Var = this.c;
        cs1 cs1Var = rz3Var.L;
        if (rz3Var.n) {
            int i = 0;
            while (true) {
                if (i < cs1Var.getChildCount()) {
                    View childAt = cs1Var.getChildAt(i);
                    if (childAt instanceof od2) {
                        od2Var = (od2) childAt;
                        String d2 = od2Var.getMessageObject().d2();
                        if (d2 == null) {
                            d2 = od2Var.getMessageObject().k.message;
                        }
                        if (od2Var.getPhotoImage().D() && d2 != null && od2Var.getMessageObject().j1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    od2Var = null;
                    break;
                }
            }
            if (od2Var != null && (yv1Var = rz3Var.a) != null) {
                yv1Var.tb(od2Var);
                String d22 = od2Var.getMessageObject().d2();
                if (!f14.a(d22) && !"🍑".equals(d22) && !"⚰".equals(d22) && !od2Var.getMessageObject().i4() && !od2Var.getMessageObject().Q2()) {
                    try {
                        od2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                rz3Var.n(od2Var, this.b, false, true);
            }
        }
    }
}
