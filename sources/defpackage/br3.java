package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class br3 extends AnimatorListenerAdapter {
    public final byte a;
    public final cr3 b;

    public br3(cr3 cr3Var, byte b) {
        this.a = b;
        this.b = cr3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cr3 cr3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = cr3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == cr3Var.e) {
                    cr3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = cr3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == cr3Var.e) {
                    cr3Var.e = null;
                    return;
                }
                return;
        }
    }
}
