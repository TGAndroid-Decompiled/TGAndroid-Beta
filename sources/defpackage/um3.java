package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class um3 extends AnimatorListenerAdapter {
    public final byte a;
    public final vm3 b;

    public um3(vm3 vm3Var, byte b) {
        this.a = b;
        this.b = vm3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vm3 vm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = vm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == vm3Var.e) {
                    vm3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = vm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == vm3Var.e) {
                    vm3Var.e = null;
                    return;
                }
                return;
        }
    }
}
