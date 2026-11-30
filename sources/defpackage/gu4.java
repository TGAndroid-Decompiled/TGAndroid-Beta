package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class gu4 implements Runnable {
    public final byte a;
    public final ku4 b;

    public gu4(ku4 ku4Var, byte b) {
        this.a = b;
        this.b = ku4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ku4 ku4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ku4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ku4Var.d0) != null && valueAnimator.isRunning())) {
                    ku4Var.j(ku4Var.M);
                    return;
                } else {
                    ku4Var.n();
                    return;
                }
            default:
                ku4Var.l();
                return;
        }
    }
}
