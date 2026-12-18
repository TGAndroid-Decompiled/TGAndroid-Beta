package defpackage;

import android.view.View;
public final class n14 implements Runnable {
    public final int a;
    public final int b;
    public final q14 c;

    public n14(q14 q14Var, int i, int i2) {
        this.c = q14Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void run() {
        bf2 bf2Var;
        zw1 zw1Var;
        q14 q14Var = this.c;
        xs1 xs1Var = q14Var.L;
        if (q14Var.n) {
            int i = 0;
            while (true) {
                if (i < xs1Var.getChildCount()) {
                    View childAt = xs1Var.getChildAt(i);
                    if (childAt instanceof bf2) {
                        bf2Var = (bf2) childAt;
                        String Y1 = bf2Var.getMessageObject().Y1();
                        if (Y1 == null) {
                            Y1 = bf2Var.getMessageObject().k.message;
                        }
                        if (bf2Var.getPhotoImage().D() && Y1 != null && bf2Var.getMessageObject().f1() == this.a) {
                            break;
                        }
                    }
                    i++;
                } else {
                    bf2Var = null;
                    break;
                }
            }
            if (bf2Var != null && (zw1Var = q14Var.a) != null) {
                zw1Var.mb(bf2Var);
                String Y12 = bf2Var.getMessageObject().Y1();
                if (!f34.a(Y12) && !"🍑".equals(Y12) && !"⚰".equals(Y12) && !bf2Var.getMessageObject().a4() && !bf2Var.getMessageObject().K2()) {
                    try {
                        bf2Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
                q14Var.n(bf2Var, this.b, false, true);
            }
        }
    }
}
