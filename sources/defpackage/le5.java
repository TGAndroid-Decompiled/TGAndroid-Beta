package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class le5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ne5 b;

    public le5(ne5 ne5Var, byte b) {
        this.a = b;
        this.b = ne5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                ne5Var.F = false;
                ne5Var.invalidate();
                return;
            case 1:
                me5 me5Var = ne5Var.b0;
                if (!ne5Var.W) {
                    f = 1.0f;
                }
                ne5Var.a0 = f;
                me5Var.setAlpha(f);
                if (ne5Var.W) {
                    i = 8;
                }
                me5Var.setVisibility(i);
                ne5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                ne5Var.H0 = null;
                je5 je5Var = ne5Var.a;
                je5Var.setRotationY(0.0f);
                if (!ne5Var.I0) {
                    je5Var.d.a();
                    return;
                }
                return;
            case 3:
                ne5Var.F = false;
                return;
            default:
                ne5Var.F = false;
                return;
        }
    }
}
