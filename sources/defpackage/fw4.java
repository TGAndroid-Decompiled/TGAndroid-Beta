package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class fw4 implements Runnable {
    public final byte a;
    public final jw4 b;

    public fw4(jw4 jw4Var, byte b) {
        this.a = b;
        this.b = jw4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        jw4 jw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = jw4Var.d0) != null && valueAnimator.isRunning())) {
                    jw4Var.j(jw4Var.M);
                    return;
                } else {
                    jw4Var.n();
                    return;
                }
            default:
                jw4Var.l();
                return;
        }
    }
}
