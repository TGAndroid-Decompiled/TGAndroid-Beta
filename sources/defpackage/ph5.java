package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ph5 extends AnimatorListenerAdapter {
    public final byte a;
    public final th5 b;

    public ph5(th5 th5Var, byte b) {
        this.a = b;
        this.b = th5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        th5 th5Var = this.b;
        switch (b) {
            case 0:
                th5Var.b.setVisibility(8);
                th5Var.I = false;
                th5Var.J = 0.0f;
                return;
            default:
                th5Var.e.setVisibility(8);
                return;
        }
    }
}
