package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e38 extends AnimatorListenerAdapter {
    public final byte a;
    public final q38 b;

    public e38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.B1 = 0.0f;
                q38Var.z1.setAlpha(1.0f);
                q38Var.z1.setVisibility(8);
                q38Var.z1.k();
                return;
            case 1:
                q38Var.T1.setTranslationY(0.0f);
                return;
            default:
                q38Var.W1 = false;
                q38Var.T1.setTranslationY(0.0f);
                q38Var.n0();
                return;
        }
    }
}
