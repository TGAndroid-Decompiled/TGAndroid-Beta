package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bd2 extends AnimatorListenerAdapter {
    public final byte a;
    public final pd2 b;

    public bd2(pd2 pd2Var, byte b) {
        this.a = b;
        this.b = pd2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pd2 pd2Var = this.b;
        switch (b) {
            case 0:
                pd2Var.W5.O0 = true;
                pd2Var.invalidate();
                return;
            default:
                pd2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
