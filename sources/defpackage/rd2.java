package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rd2 extends AnimatorListenerAdapter {
    public final byte a;
    public final yd2 b;

    public rd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.T5.O0 = true;
                yd2Var.invalidate();
                return;
            default:
                yd2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
