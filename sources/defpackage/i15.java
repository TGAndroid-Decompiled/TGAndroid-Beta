package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class i15 implements Runnable {
    public final byte a;
    public final m15 b;

    public i15(m15 m15Var, byte b) {
        this.a = b;
        this.b = m15Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = m15Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = m15Var.g0) != null && valueAnimator.isRunning())) {
                    m15Var.j(m15Var.P);
                    return;
                } else {
                    m15Var.n();
                    return;
                }
            default:
                m15Var.l();
                return;
        }
    }
}
