package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class da2 extends AnimatorListenerAdapter {
    public final byte a;
    public final va2 b;

    public da2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                va2Var.T.setTranslationY(0.0f);
                return;
            case 1:
                va2Var.T.setTranslationY(0.0f);
                return;
            default:
                va2Var.u1 = false;
                va2Var.T.setTranslationY(0.0f);
                va2Var.o0();
                return;
        }
    }
}
