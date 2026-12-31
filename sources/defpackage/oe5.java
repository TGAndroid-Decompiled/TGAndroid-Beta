package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oe5 extends AnimatorListenerAdapter {
    public final byte a;
    public final qe5 b;

    public oe5(qe5 qe5Var, byte b) {
        this.a = b;
        this.b = qe5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        qe5 qe5Var = this.b;
        switch (b) {
            case 0:
                qe5Var.I = false;
                qe5Var.invalidate();
                return;
            case 1:
                pe5 pe5Var = qe5Var.e0;
                if (!qe5Var.c0) {
                    f = 1.0f;
                }
                qe5Var.d0 = f;
                pe5Var.setAlpha(f);
                if (qe5Var.c0) {
                    i = 8;
                }
                pe5Var.setVisibility(i);
                qe5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                qe5Var.K0 = null;
                me5 me5Var = qe5Var.a;
                me5Var.setRotationY(0.0f);
                if (!qe5Var.L0) {
                    me5Var.d.a();
                    return;
                }
                return;
            case 3:
                qe5Var.I = false;
                return;
            default:
                qe5Var.I = false;
                return;
        }
    }
}
