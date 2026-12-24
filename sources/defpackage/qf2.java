package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qf2 extends AnimatorListenerAdapter {
    public final byte a;
    public final eg2 b;

    public qf2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                eg2Var.W5.O0 = true;
                eg2Var.invalidate();
                return;
            default:
                eg2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
