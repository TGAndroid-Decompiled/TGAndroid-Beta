package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class m25 implements Runnable {
    public final byte a;
    public final q25 b;

    public m25(q25 q25Var, byte b) {
        this.a = b;
        this.b = q25Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        q25 q25Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = q25Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = q25Var.g0) != null && valueAnimator.isRunning())) {
                    q25Var.j(q25Var.P);
                    return;
                } else {
                    q25Var.n();
                    return;
                }
            default:
                q25Var.l();
                return;
        }
    }
}
