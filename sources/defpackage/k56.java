package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k56 extends AnimatorListenerAdapter {
    public final byte a;
    public final t56 b;

    public k56(t56 t56Var, byte b) {
        this.a = b;
        this.b = t56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t56 t56Var = this.b;
        switch (b) {
            case 0:
                t56Var.O1.setTranslationY(0.0f);
                return;
            default:
                t56Var.R1 = false;
                t56Var.O1.setTranslationY(0.0f);
                t56Var.d0();
                return;
        }
    }
}
