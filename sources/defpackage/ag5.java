package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ag5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fg5 b;

    public ag5(fg5 fg5Var, byte b) {
        this.a = b;
        this.b = fg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fg5 fg5Var = this.b;
        switch (b) {
            case 0:
                fg5Var.b.setVisibility(8);
                fg5Var.F = false;
                fg5Var.G = 0.0f;
                return;
            default:
                fg5Var.e.setVisibility(8);
                return;
        }
    }
}
