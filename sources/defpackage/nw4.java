package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class nw4 implements Runnable {
    public final byte a;
    public final rw4 b;

    public nw4(rw4 rw4Var, byte b) {
        this.a = b;
        this.b = rw4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        rw4 rw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = rw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = rw4Var.d0) != null && valueAnimator.isRunning())) {
                    rw4Var.j(rw4Var.M);
                    return;
                } else {
                    rw4Var.n();
                    return;
                }
            default:
                rw4Var.l();
                return;
        }
    }
}
