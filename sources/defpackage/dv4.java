package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class dv4 implements Runnable {
    public final byte a;
    public final hv4 b;

    public dv4(hv4 hv4Var, byte b) {
        this.a = b;
        this.b = hv4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        hv4 hv4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = hv4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = hv4Var.d0) != null && valueAnimator.isRunning())) {
                    hv4Var.j(hv4Var.M);
                    return;
                } else {
                    hv4Var.n();
                    return;
                }
            default:
                hv4Var.l();
                return;
        }
    }
}
