package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class e01 extends AnimatorListenerAdapter {
    public final byte a;
    public final f01 b;

    public e01(f01 f01Var, byte b) {
        this.a = b;
        this.b = f01Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f01 f01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = f01Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    f01Var.h = null;
                }
                v28.e().k(102, 512);
                return;
            case 1:
                f01Var.H = 0.0f;
                h01 h01Var = f01Var.K;
                h01Var.b.setTranslationX(0.0f);
                h01Var.c.invalidate();
                return;
            case 2:
                h01 h01Var2 = f01Var.K;
                h01Var2.P0 = true;
                h01Var2.b.setTranslationX(f01Var.getMeasuredWidth());
                h01Var2.dismiss();
                h01Var2.c.invalidate();
                return;
            default:
                h01 h01Var3 = f01Var.K;
                h01Var3.b.setTranslationY(0.0f);
                h01Var3.b0();
                h01Var3.j0(h01Var3.b.getTranslationY());
                f01Var.invalidate();
                return;
        }
    }
}
