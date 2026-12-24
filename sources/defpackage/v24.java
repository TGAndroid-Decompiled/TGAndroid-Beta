package defpackage;

import android.view.View;
public final class v24 implements Runnable {
    public final int a;
    public final int b;
    public final y24 c;

    public v24(y24 y24Var, int i, int i2) {
        this.c = y24Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        eg2 eg2Var;
        yx1 yx1Var;
        y24 y24Var = this.c;
        vt1 vt1Var = y24Var.L;
        if (y24Var.n) {
            int i = 0;
            while (true) {
                if (i < vt1Var.getChildCount()) {
                    View childAt = vt1Var.getChildAt(i);
                    if (childAt instanceof eg2) {
                        eg2Var = (eg2) childAt;
                        String c2 = eg2Var.getMessageObject().c2();
                        if (c2 == null) {
                            c2 = eg2Var.getMessageObject().k.message;
                        }
                        if (eg2Var.getPhotoImage().D() && c2 != null && eg2Var.getMessageObject().i1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    eg2Var = null;
                    break;
                }
            }
            if (eg2Var != null && (yx1Var = y24Var.a) != null) {
                yx1Var.pb(eg2Var);
                String c22 = eg2Var.getMessageObject().c2();
                if (!n44.a(c22) && !"🍑".equals(c22) && !"⚰".equals(c22) && !eg2Var.getMessageObject().h4() && !eg2Var.getMessageObject().P2()) {
                    try {
                        eg2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                y24Var.n(eg2Var, this.b, false, true);
            }
        }
    }
}
