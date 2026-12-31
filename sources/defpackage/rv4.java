package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class rv4 implements Runnable {
    public final byte a;
    public final vv4 b;

    public rv4(vv4 vv4Var, byte b) {
        this.a = b;
        this.b = vv4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        vv4 vv4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = vv4Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = vv4Var.g0) != null && valueAnimator.isRunning())) {
                    vv4Var.j(vv4Var.P);
                    return;
                } else {
                    vv4Var.n();
                    return;
                }
            default:
                vv4Var.l();
                return;
        }
    }
}
