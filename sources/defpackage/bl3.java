package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final cl3 b;

    public bl3(cl3 cl3Var, byte b) {
        this.a = b;
        this.b = cl3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = cl3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == cl3Var.e) {
                    cl3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = cl3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == cl3Var.e) {
                    cl3Var.e = null;
                    return;
                }
                return;
        }
    }
}
