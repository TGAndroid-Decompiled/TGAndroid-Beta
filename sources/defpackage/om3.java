package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class om3 extends AnimatorListenerAdapter {
    public final byte a;
    public final pm3 b;

    public om3(pm3 pm3Var, byte b) {
        this.a = b;
        this.b = pm3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pm3 pm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = pm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == pm3Var.e) {
                    pm3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = pm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == pm3Var.e) {
                    pm3Var.e = null;
                    return;
                }
                return;
        }
    }
}
