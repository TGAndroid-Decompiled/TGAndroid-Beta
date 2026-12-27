package defpackage;

import android.view.View;
public final class q24 implements Runnable {
    public final int a;
    public final int b;
    public final t24 c;

    public q24(t24 t24Var, int i, int i2) {
        this.c = t24Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        wf2 wf2Var;
        rx1 rx1Var;
        t24 t24Var = this.c;
        pt1 pt1Var = t24Var.L;
        if (t24Var.n) {
            int i = 0;
            while (true) {
                if (i < pt1Var.getChildCount()) {
                    View childAt = pt1Var.getChildAt(i);
                    if (childAt instanceof wf2) {
                        wf2Var = (wf2) childAt;
                        String c2 = wf2Var.getMessageObject().c2();
                        if (c2 == null) {
                            c2 = wf2Var.getMessageObject().k.message;
                        }
                        if (wf2Var.getPhotoImage().D() && c2 != null && wf2Var.getMessageObject().i1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    wf2Var = null;
                    break;
                }
            }
            if (wf2Var != null && (rx1Var = t24Var.a) != null) {
                rx1Var.tb(wf2Var);
                String c22 = wf2Var.getMessageObject().c2();
                if (!i44.a(c22) && !"🍑".equals(c22) && !"⚰".equals(c22) && !wf2Var.getMessageObject().h4() && !wf2Var.getMessageObject().P2()) {
                    try {
                        wf2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                t24Var.n(wf2Var, this.b, false, true);
            }
        }
    }
}
