package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g7 extends AnimatorListenerAdapter {
    public final byte a;
    public final t7 b;

    public g7(t7 t7Var, byte b) {
        this.a = b;
        this.b = t7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t7 t7Var = this.b;
        switch (b) {
            case 0:
                t7Var.s.setVisibility(4);
                t7Var.w = null;
                return;
            default:
                t7Var.w = null;
                return;
        }
    }
}
