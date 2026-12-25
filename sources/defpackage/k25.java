package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class k25 implements Runnable {
    public final byte a;
    public final o25 b;

    public k25(o25 o25Var, byte b) {
        this.a = b;
        this.b = o25Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        o25 o25Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = o25Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = o25Var.g0) != null && valueAnimator.isRunning())) {
                    o25Var.j(o25Var.P);
                    return;
                } else {
                    o25Var.n();
                    return;
                }
            default:
                o25Var.l();
                return;
        }
    }
}
