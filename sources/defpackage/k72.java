package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k72 extends AnimatorListenerAdapter {
    public final byte a;
    public final b82 b;

    public k72(b82 b82Var, byte b) {
        this.a = b;
        this.b = b82Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                b82Var.Q.setTranslationY(0.0f);
                return;
            case 1:
                b82Var.Q.setTranslationY(0.0f);
                return;
            default:
                b82Var.r1 = false;
                b82Var.Q.setTranslationY(0.0f);
                b82Var.o0();
                return;
        }
    }
}
