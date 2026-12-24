package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dr3 extends AnimatorListenerAdapter {
    public final byte a;
    public final er3 b;

    public dr3(er3 er3Var, byte b) {
        this.a = b;
        this.b = er3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        er3 er3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = er3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == er3Var.e) {
                    er3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = er3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == er3Var.e) {
                    er3Var.e = null;
                    return;
                }
                return;
        }
    }
}
