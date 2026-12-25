package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qx8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xx8 b;

    public qx8(xx8 xx8Var, byte b) {
        this.a = b;
        this.b = xx8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xx8 xx8Var = this.b;
        switch (b) {
            case 0:
                xx8Var.V.setTranslationY(0.0f);
                return;
            case 1:
                xx8Var.V.setTranslationY(0.0f);
                return;
            default:
                xx8Var.V.setTranslationY(0.0f);
                xx8Var.v0();
                return;
        }
    }
}
