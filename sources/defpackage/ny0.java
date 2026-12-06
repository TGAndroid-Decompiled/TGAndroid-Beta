package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class ny0 extends AnimatorListenerAdapter {
    public final byte a;
    public final oy0 b;

    public ny0(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = oy0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    oy0Var.h = null;
                }
                yt7.e().k(102, 512);
                return;
            case 1:
                oy0Var.E = 0.0f;
                qy0 qy0Var = oy0Var.H;
                qy0Var.b.setTranslationX(0.0f);
                qy0Var.c.invalidate();
                return;
            case 2:
                qy0 qy0Var2 = oy0Var.H;
                qy0Var2.M0 = true;
                qy0Var2.b.setTranslationX(oy0Var.getMeasuredWidth());
                qy0Var2.dismiss();
                qy0Var2.c.invalidate();
                return;
            default:
                qy0 qy0Var3 = oy0Var.H;
                qy0Var3.b.setTranslationY(0.0f);
                qy0Var3.b0();
                qy0Var3.j0(qy0Var3.b.getTranslationY());
                oy0Var.invalidate();
                return;
        }
    }
}
