package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final bd2 b;

    public uc2(bd2 bd2Var, byte b) {
        this.a = b;
        this.b = bd2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bd2 bd2Var = this.b;
        switch (b) {
            case 0:
                bd2Var.Q5.O0 = true;
                bd2Var.invalidate();
                return;
            default:
                bd2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
