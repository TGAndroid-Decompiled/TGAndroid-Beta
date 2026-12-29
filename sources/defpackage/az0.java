package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class az0 extends AnimatorListenerAdapter {
    public final byte a;
    public final bz0 b;

    public az0(bz0 bz0Var, byte b) {
        this.a = b;
        this.b = bz0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bz0 bz0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = bz0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bz0Var.h = null;
                }
                ex7.e().k(102, 512);
                return;
            case 1:
                bz0Var.H = 0.0f;
                dz0 dz0Var = bz0Var.K;
                dz0Var.b.setTranslationX(0.0f);
                dz0Var.c.invalidate();
                return;
            case 2:
                dz0 dz0Var2 = bz0Var.K;
                dz0Var2.P0 = true;
                dz0Var2.b.setTranslationX(bz0Var.getMeasuredWidth());
                dz0Var2.dismiss();
                dz0Var2.c.invalidate();
                return;
            default:
                dz0 dz0Var3 = bz0Var.K;
                dz0Var3.b.setTranslationY(0.0f);
                dz0Var3.c0();
                dz0Var3.k0(dz0Var3.b.getTranslationY());
                bz0Var.invalidate();
                return;
        }
    }
}
