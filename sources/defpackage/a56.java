package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a56 extends AnimatorListenerAdapter {
    public final byte a;
    public final j56 b;

    public a56(j56 j56Var, byte b) {
        this.a = b;
        this.b = j56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j56 j56Var = this.b;
        switch (b) {
            case 0:
                j56Var.K1.setTranslationY(0.0f);
                return;
            default:
                j56Var.N1 = false;
                j56Var.K1.setTranslationY(0.0f);
                j56Var.d0();
                return;
        }
    }
}
