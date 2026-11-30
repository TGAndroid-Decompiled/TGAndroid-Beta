package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final el3 b;

    public dl3(el3 el3Var, byte b) {
        this.a = b;
        this.b = el3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        el3 el3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = el3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == el3Var.e) {
                    el3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = el3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == el3Var.e) {
                    el3Var.e = null;
                    return;
                }
                return;
        }
    }
}
