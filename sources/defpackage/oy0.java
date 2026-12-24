package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class oy0 extends AnimatorListenerAdapter {
    public final byte a;
    public final py0 b;

    public oy0(py0 py0Var, byte b) {
        this.a = b;
        this.b = py0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        py0 py0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = py0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    py0Var.h = null;
                }
                xw7.e().k(102, 512);
                return;
            case 1:
                py0Var.E = 0.0f;
                ry0 ry0Var = py0Var.H;
                ry0Var.b.setTranslationX(0.0f);
                ry0Var.c.invalidate();
                return;
            case 2:
                ry0 ry0Var2 = py0Var.H;
                ry0Var2.M0 = true;
                ry0Var2.b.setTranslationX(py0Var.getMeasuredWidth());
                ry0Var2.dismiss();
                ry0Var2.c.invalidate();
                return;
            default:
                ry0 ry0Var3 = py0Var.H;
                ry0Var3.b.setTranslationY(0.0f);
                ry0Var3.b0();
                ry0Var3.j0(ry0Var3.b.getTranslationY());
                py0Var.invalidate();
                return;
        }
    }
}
