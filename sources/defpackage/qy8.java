package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qy8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xy8 b;

    public qy8(xy8 xy8Var, byte b) {
        this.a = b;
        this.b = xy8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xy8 xy8Var = this.b;
        switch (b) {
            case 0:
                xy8Var.V.setTranslationY(0.0f);
                return;
            case 1:
                xy8Var.V.setTranslationY(0.0f);
                return;
            default:
                xy8Var.V.setTranslationY(0.0f);
                xy8Var.u0();
                return;
        }
    }
}
