package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b56 extends AnimatorListenerAdapter {
    public final byte a;
    public final k56 b;

    public b56(k56 k56Var, byte b) {
        this.a = b;
        this.b = k56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k56 k56Var = this.b;
        switch (b) {
            case 0:
                k56Var.K1.setTranslationY(0.0f);
                return;
            default:
                k56Var.N1 = false;
                k56Var.K1.setTranslationY(0.0f);
                k56Var.d0();
                return;
        }
    }
}
