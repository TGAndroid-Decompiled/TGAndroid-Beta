package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ln3 b;

    public kn3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ln3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == ln3Var.e) {
                    ln3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = ln3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == ln3Var.e) {
                    ln3Var.e = null;
                    return;
                }
                return;
        }
    }
}
