package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ro4 b;

    public lo4(ro4 ro4Var, byte b) {
        this.a = b;
        this.b = ro4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ro4 ro4Var = this.b;
        switch (b) {
            case 0:
                ro4Var.a.c(false, true);
                return;
            default:
                ro4Var.y = null;
                return;
        }
    }
}
