package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class kw4 implements Runnable {
    public final byte a;
    public final ow4 b;

    public kw4(ow4 ow4Var, byte b) {
        this.a = b;
        this.b = ow4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ow4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ow4Var.d0) != null && valueAnimator.isRunning())) {
                    ow4Var.j(ow4Var.M);
                    return;
                } else {
                    ow4Var.n();
                    return;
                }
            default:
                ow4Var.l();
                return;
        }
    }
}
