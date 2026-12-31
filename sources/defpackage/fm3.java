package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fm3 extends AnimatorListenerAdapter {
    public final byte a;
    public final gm3 b;

    public fm3(gm3 gm3Var, byte b) {
        this.a = b;
        this.b = gm3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gm3 gm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = gm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == gm3Var.e) {
                    gm3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = gm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == gm3Var.e) {
                    gm3Var.e = null;
                    return;
                }
                return;
        }
    }
}
