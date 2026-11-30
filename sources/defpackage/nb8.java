package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nb8 extends AnimatorListenerAdapter {
    public final byte a;
    public final pb8 b;

    public nb8(pb8 pb8Var, byte b) {
        this.a = b;
        this.b = pb8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pb8 pb8Var = this.b;
        switch (b) {
            case 0:
                pb8Var.s = null;
                return;
            default:
                pb8Var.w = null;
                return;
        }
    }
}
