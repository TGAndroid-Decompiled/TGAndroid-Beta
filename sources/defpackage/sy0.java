package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class sy0 extends AnimatorListenerAdapter {
    public final byte a;
    public final ty0 b;

    public sy0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ty0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ty0Var.h = null;
                }
                ov7.e().k(102, 512);
                return;
            case 1:
                ty0Var.E = 0.0f;
                vy0 vy0Var = ty0Var.H;
                vy0Var.b.setTranslationX(0.0f);
                vy0Var.c.invalidate();
                return;
            case 2:
                vy0 vy0Var2 = ty0Var.H;
                vy0Var2.M0 = true;
                vy0Var2.b.setTranslationX(ty0Var.getMeasuredWidth());
                vy0Var2.dismiss();
                vy0Var2.c.invalidate();
                return;
            default:
                vy0 vy0Var3 = ty0Var.H;
                vy0Var3.b.setTranslationY(0.0f);
                vy0Var3.b0();
                vy0Var3.j0(vy0Var3.b.getTranslationY());
                ty0Var.invalidate();
                return;
        }
    }
}
