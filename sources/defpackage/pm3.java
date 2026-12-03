package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pm3 extends AnimatorListenerAdapter {
    public final byte a;
    public final qm3 b;

    public pm3(qm3 qm3Var, byte b) {
        this.a = b;
        this.b = qm3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qm3 qm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = qm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == qm3Var.e) {
                    qm3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = qm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == qm3Var.e) {
                    qm3Var.e = null;
                    return;
                }
                return;
        }
    }
}
