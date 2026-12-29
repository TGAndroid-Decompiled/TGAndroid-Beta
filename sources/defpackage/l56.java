package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l56 extends AnimatorListenerAdapter {
    public final byte a;
    public final u56 b;

    public l56(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                u56Var.O1.setTranslationY(0.0f);
                return;
            default:
                u56Var.R1 = false;
                u56Var.O1.setTranslationY(0.0f);
                u56Var.d0();
                return;
        }
    }
}
