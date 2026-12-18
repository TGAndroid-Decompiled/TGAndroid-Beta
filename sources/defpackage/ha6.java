package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ha6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ra6 b;

    public ha6(ra6 ra6Var, byte b) {
        this.a = b;
        this.b = ra6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                ra6Var.N1.setTranslationY(0.0f);
                return;
            default:
                ra6Var.Q1 = false;
                ra6Var.N1.setTranslationY(0.0f);
                ra6Var.d0();
                return;
        }
    }
}
