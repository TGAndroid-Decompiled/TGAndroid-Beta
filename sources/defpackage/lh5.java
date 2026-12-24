package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final qh5 b;

    public lh5(qh5 qh5Var, byte b) {
        this.a = b;
        this.b = qh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qh5 qh5Var = this.b;
        switch (b) {
            case 0:
                qh5Var.b.setVisibility(8);
                qh5Var.F = false;
                qh5Var.G = 0.0f;
                return;
            default:
                qh5Var.e.setVisibility(8);
                return;
        }
    }
}
