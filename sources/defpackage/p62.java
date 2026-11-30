package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p62 extends AnimatorListenerAdapter {
    public final byte a;
    public final g72 b;

    public p62(g72 g72Var, byte b) {
        this.a = b;
        this.b = g72Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g72 g72Var = this.b;
        switch (b) {
            case 0:
                g72Var.F.setTranslationY(0.0f);
                return;
            case 1:
                g72Var.F.setTranslationY(0.0f);
                return;
            default:
                g72Var.g1 = false;
                g72Var.F.setTranslationY(0.0f);
                g72Var.Z();
                return;
        }
    }
}
