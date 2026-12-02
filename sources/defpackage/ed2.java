package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ed2 extends AnimatorListenerAdapter {
    public final byte a;
    public final ld2 b;

    public ed2(ld2 ld2Var, byte b) {
        this.a = b;
        this.b = ld2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ld2 ld2Var = this.b;
        switch (b) {
            case 0:
                ld2Var.T5.O0 = true;
                ld2Var.invalidate();
                return;
            default:
                ld2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
