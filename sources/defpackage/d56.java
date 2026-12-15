package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d56 extends AnimatorListenerAdapter {
    public final byte a;
    public final m56 b;

    public d56(m56 m56Var, byte b) {
        this.a = b;
        this.b = m56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m56 m56Var = this.b;
        switch (b) {
            case 0:
                m56Var.K1.setTranslationY(0.0f);
                return;
            default:
                m56Var.N1 = false;
                m56Var.K1.setTranslationY(0.0f);
                m56Var.d0();
                return;
        }
    }
}
