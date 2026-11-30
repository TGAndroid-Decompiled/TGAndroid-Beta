package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kb5 extends AnimatorListenerAdapter {
    public final byte a;
    public final pb5 b;

    public kb5(pb5 pb5Var, byte b) {
        this.a = b;
        this.b = pb5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pb5 pb5Var = this.b;
        switch (b) {
            case 0:
                pb5Var.b.setVisibility(8);
                pb5Var.F = false;
                pb5Var.G = 0.0f;
                return;
            default:
                pb5Var.e.setVisibility(8);
                return;
        }
    }
}
