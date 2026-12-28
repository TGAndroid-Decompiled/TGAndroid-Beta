package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ad2 extends AnimatorListenerAdapter {
    public final byte a;
    public final od2 b;

    public ad2(od2 od2Var, byte b) {
        this.a = b;
        this.b = od2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        od2 od2Var = this.b;
        switch (b) {
            case 0:
                od2Var.W5.O0 = true;
                od2Var.invalidate();
                return;
            default:
                od2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
