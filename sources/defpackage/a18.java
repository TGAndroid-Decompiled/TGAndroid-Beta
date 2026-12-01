package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a18 extends AnimatorListenerAdapter {
    public final byte a;
    public final m18 b;

    public a18(m18 m18Var, byte b) {
        this.a = b;
        this.b = m18Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.R1 = 0.0f;
                m18Var.P1.setAlpha(1.0f);
                m18Var.P1.setVisibility(8);
                m18Var.P1.k();
                return;
            case 1:
                m18Var.j2.setTranslationY(0.0f);
                return;
            default:
                m18Var.m2 = false;
                m18Var.j2.setTranslationY(0.0f);
                m18Var.t0();
                return;
        }
    }
}
