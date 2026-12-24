package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final jh5 b;

    public hh5(jh5 jh5Var, byte b) {
        this.a = b;
        this.b = jh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                jh5Var.F = false;
                jh5Var.invalidate();
                return;
            case 1:
                ih5 ih5Var = jh5Var.b0;
                if (!jh5Var.W) {
                    f = 1.0f;
                }
                jh5Var.a0 = f;
                ih5Var.setAlpha(f);
                if (jh5Var.W) {
                    i = 8;
                }
                ih5Var.setVisibility(i);
                jh5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                jh5Var.H0 = null;
                fh5 fh5Var = jh5Var.a;
                fh5Var.setRotationY(0.0f);
                if (!jh5Var.I0) {
                    fh5Var.d.a();
                    return;
                }
                return;
            case 3:
                jh5Var.F = false;
                return;
            default:
                jh5Var.F = false;
                return;
        }
    }
}
