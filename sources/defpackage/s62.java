package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s62 extends AnimatorListenerAdapter {
    public final byte a;
    public final i72 b;

    public s62(i72 i72Var, byte b) {
        this.a = b;
        this.b = i72Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i72 i72Var = this.b;
        switch (b) {
            case 0:
                i72Var.T.setTranslationY(0.0f);
                return;
            case 1:
                i72Var.T.setTranslationY(0.0f);
                return;
            default:
                i72Var.u1 = false;
                i72Var.T.setTranslationY(0.0f);
                i72Var.o0();
                return;
        }
    }
}
