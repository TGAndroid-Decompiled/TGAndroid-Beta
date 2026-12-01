package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class cv4 implements Runnable {
    public final byte a;
    public final gv4 b;

    public cv4(gv4 gv4Var, byte b) {
        this.a = b;
        this.b = gv4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        gv4 gv4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = gv4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = gv4Var.d0) != null && valueAnimator.isRunning())) {
                    gv4Var.j(gv4Var.M);
                    return;
                } else {
                    gv4Var.n();
                    return;
                }
            default:
                gv4Var.l();
                return;
        }
    }
}
