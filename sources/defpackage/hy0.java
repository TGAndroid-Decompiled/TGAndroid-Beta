package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class hy0 extends AnimatorListenerAdapter {
    public final byte a;
    public final iy0 b;

    public hy0(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = iy0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    iy0Var.h = null;
                }
                ds7.e().k(100, 512);
                return;
            case 1:
                iy0Var.E = 0.0f;
                ky0 ky0Var = iy0Var.H;
                ky0Var.b.setTranslationX(0.0f);
                ky0Var.c.invalidate();
                return;
            case 2:
                ky0 ky0Var2 = iy0Var.H;
                ky0Var2.M0 = true;
                ky0Var2.b.setTranslationX(iy0Var.getMeasuredWidth());
                ky0Var2.dismiss();
                ky0Var2.c.invalidate();
                return;
            default:
                ky0 ky0Var3 = iy0Var.H;
                ky0Var3.b.setTranslationY(0.0f);
                ky0Var3.b0();
                ky0Var3.j0(ky0Var3.b.getTranslationY());
                iy0Var.invalidate();
                return;
        }
    }
}
