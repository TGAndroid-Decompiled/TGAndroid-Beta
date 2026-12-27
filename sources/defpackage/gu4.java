package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gu4 extends AnimatorListenerAdapter {
    public final byte a;
    public final mu4 b;

    public gu4(mu4 mu4Var, byte b) {
        this.a = b;
        this.b = mu4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mu4 mu4Var = this.b;
        switch (b) {
            case 0:
                mu4Var.a.c(false, true);
                return;
            default:
                mu4Var.z = null;
                return;
        }
    }
}
